import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { UserService } from '../../../../core/services/user.service';
import { AuthService } from '../../../../core/services/auth.service';

@Component({
  selector: 'app-claim-release',
  imports: [CommonModule, FormsModule],
  templateUrl: './claim-release.component.html',
  styleUrl: './claim-release.component.css'
})
export class ClaimReleaseComponent {

  requests: any[] = [];

  searchText = '';
  statusFilter = '';

  showModal = false;
  isEdit = false;

  viewMode = 'grid';

  // FILES
  copyrightProofFile!: File;
  identityProofFile!: File;

  form: any = {
    artistId: '',
    artistName: '',

    releaseTitle: '',
    songTitle: '',

    youtubeVideoUrl: '',
    youtubeChannelUrl: '',

    distributorName: '',
    labelName: '',

    upc: '',
    isrc: '',

    email: '',
    phoneNumber: '',

    acceptedTerms: false
  };

  constructor(
    private userService: UserService,
    private authService: AuthService
  ) { }

  ngOnInit() {
    this.getRequests();
  }

  // =========================
  // GET REQUESTS
  // =========================

  getRequests() {

    const user = this.authService.getUser();

    if (!user?.data?.id) return;

    this.userService.getUserClaimReleases(user.data.id)
      .subscribe({
        next: (res: any) => {
          this.requests = res.data || [];
        },
        error: (err) => console.error(err)
      });
  }

  // =========================
  // FILTER
  // =========================

  filteredRequests() {

    return this.requests.filter((r: any) => {

      const matchesSearch =
        r.artistName?.toLowerCase().includes(this.searchText.toLowerCase()) ||
        r.releaseTitle?.toLowerCase().includes(this.searchText.toLowerCase()) ||
        r.songTitle?.toLowerCase().includes(this.searchText.toLowerCase());

      const matchesStatus =
        this.statusFilter
          ? r.status === this.statusFilter
          : true;

      return matchesSearch && matchesStatus;
    });
  }

  // =========================
  // TOGGLE VIEW
  // =========================

  toggleView() {

    this.viewMode =
      this.viewMode === 'grid'
        ? 'table'
        : 'grid';
  }

  // =========================
  // NEW REQUEST
  // =========================

  newRequest() {

    this.isEdit = false;

    this.form = {
      artistId: '',
      artistName: '',

      releaseTitle: '',
      songTitle: '',

      youtubeVideoUrl: '',
      youtubeChannelUrl: '',

      distributorName: '',
      labelName: '',

      upc: '',
      isrc: '',

      email: '',
      phoneNumber: '',

      acceptedTerms: false
    };

    this.showModal = true;
  }

  // =========================
  // EDIT REQUEST
  // =========================

  editRequest(r: any) {

    this.form = { ...r };

    this.isEdit = true;

    this.showModal = true;
  }

  // =========================
  // CLOSE MODAL
  // =========================

  closeModal() {
    this.showModal = false;
  }

  // =========================
  // FILE SELECT
  // =========================

  onCopyrightProofSelect(event: any) {

    const file = event.target.files[0];

    if (!file) return;

    this.copyrightProofFile = file;
  }

  onIdentityProofSelect(event: any) {

    const file = event.target.files[0];

    if (!file) return;

    this.identityProofFile = file;
  }

  // =========================
  // SAVE REQUEST
  // =========================

  saveRequest() {

    const user = this.authService.getUser();

    if (!user?.data?.id) return;

    const payload = {

      userId: user.data.id,

      artistId: this.form.artistId,
      artistName: this.form.artistName,

      releaseTitle: this.form.releaseTitle,
      songTitle: this.form.songTitle,

      youtubeVideoUrl: this.form.youtubeVideoUrl,
      youtubeChannelUrl: this.form.youtubeChannelUrl,

      distributorName: this.form.distributorName,
      labelName: this.form.labelName,

      upc: this.form.upc,
      isrc: this.form.isrc,

      email: this.form.email,
      phoneNumber: this.form.phoneNumber,

      acceptedTerms: this.form.acceptedTerms
    };

    // UPDATE
    // UPDATE
    if (this.isEdit) {

      this.userService.updateClaimRelease(
        this.form.id,
        payload
      ).subscribe({

        next: () => {

          alert('Updated successfully');

          this.getRequests();

          this.closeModal();
        },

        error: (err) => console.error(err)
      });

    }

    // CREATE
    else {

      this.userService.createClaimRelease(
        payload
      ).subscribe({

        next: () => {

          alert('Created successfully');

          this.getRequests();

          this.closeModal();
        },

        error: (err) => console.error(err)
      });
    }


  }

  // =========================
  // DELETE REQUEST
  // =========================

  deleteRequest(id: number) {

    if (!confirm('Delete this request?')) return;

    this.userService.deleteClaimRelease(id)
      .subscribe({

        next: () => {

          this.requests =
            this.requests.filter(r => r.id !== id);

          alert('Deleted successfully');
        },

        error: (err) => console.error(err)
      });
  }

}