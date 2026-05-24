
import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { UserService } from '../../../../core/services/user.service';
import { AuthService } from '../../../../core/services/auth.service';


@Component({
  selector: 'app-oac',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './oac.component.html',
  styleUrl: './oac.component.css'
})
export class OacComponent {

  oacRequests: any[] = [];
  loading = false;

  showModal = false;
  isEdit = false;

  viewMode = 'grid';

  searchText = '';
  statusFilter = '';

  form: any = {
    email: '',
    phoneNumber: '',

    instagramUrl: '',
    facebookUrl: '',
    websiteUrl: '',

    distributorName: '',
    labelName: '',
    upc: '',
    isrc: '',

    acceptedTerms: false,

    links: [
      {
        name: '',
        link: ''
      }
    ]
  };

  artistImageFile!: File;
  identityProofFile!: File;

  constructor(
    private router: Router,
    private userService: UserService,
    private authService: AuthService
  ) { }

  ngOnInit() {
    this.getOacRequests();
  }

  // =========================
  // GET REQUESTS
  // =========================

  getOacRequests() {

    const user = this.authService.getUser();

    if (!user?.data?.id) return;

    this.loading = true;

    this.userService.getUserOacRequests(user.data.id).subscribe({
      next: (res: any) => {
        this.oacRequests = res.data || [];
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
  }

  // =========================
  // FILTER
  // =========================

  filteredRequests() {

    return this.oacRequests.filter((r: any) => {

      const matchesSearch =
        r.email?.toLowerCase().includes(this.searchText.toLowerCase()) ||
        r.labelName?.toLowerCase().includes(this.searchText.toLowerCase());

      const matchesStatus =
        this.statusFilter
          ? r.status === this.statusFilter
          : true;

      return matchesSearch && matchesStatus;
    });
  }

  // =========================
  // VIEW
  // =========================

  toggleView() {
    this.viewMode =
      this.viewMode === 'grid'
        ? 'table'
        : 'grid';
  }

  // =========================
  // MODAL
  // =========================

  newRequest() {

    this.isEdit = false;

    this.form = {
      email: '',
      phoneNumber: '',

      instagramUrl: '',
      facebookUrl: '',
      websiteUrl: '',

      distributorName: '',
      labelName: '',
      upc: '',
      isrc: '',

      acceptedTerms: false,

      links: [
        {
          name: '',
          link: ''
        }
      ]
    };

    this.showModal = true;
  }

  editRequest(r: any) {

    this.form = {
      ...r,
      links: r.links?.length
        ? r.links
        : [{ name: '', link: '' }]
    };

    this.isEdit = true;
    this.showModal = true;
  }

  closeModal() {
    this.showModal = false;
  }

  // =========================
  // LINKS
  // =========================

  addLink() {
    this.form.links.push({
      name: '',
      link: ''
    });
  }

  removeLink(index: number) {
    this.form.links.splice(index, 1);
  }

  // =========================
  // FILES
  // =========================

  onArtistImageSelect(event: any) {
    this.artistImageFile = event.target.files[0];
  }

  onIdentityProofSelect(event: any) {
    this.identityProofFile = event.target.files[0];
  }

  // =========================
  // SAVE
  // =========================

  saveRequest() {

    const user = this.authService.getUser();

    if (!user?.data?.id) return;

    const payload = {

      userId: user.data.id,

      artistId: this.form.artistId,

      email: this.form.email,

      phoneNumber: this.form.phoneNumber,

      instagramUrl: this.form.instagramUrl,

      facebookUrl: this.form.facebookUrl,

      websiteUrl: this.form.websiteUrl,

      distributorName: this.form.distributorName,

      labelName: this.form.labelName,

      upc: this.form.upc,

      isrc: this.form.isrc,

      acceptedTerms: this.form.acceptedTerms,

      links: this.form.links
    };

    if (this.isEdit) {

      this.userService.updateOacRequest(
        this.form.id,
        payload
      ).subscribe({
        next: () => {

          alert('Updated successfully');

          this.getOacRequests();

          this.closeModal();
        },
        error: (err) => console.error(err)
      });

    } else {

      this.userService.createOacRequest(
        payload
      ).subscribe({
        next: () => {

          alert('Created successfully');

          this.getOacRequests();

          this.closeModal();
        },
        error: (err) => console.error(err)
      });

    }
  }

  // =========================
  // DELETE
  // =========================

  deleteRequest(id: number) {

    if (!confirm('Delete this OAC request?')) return;

    this.userService.deleteOacRequest(id).subscribe({
      next: () => {
        this.oacRequests =
          this.oacRequests.filter(r => r.id !== id);

        alert('Deleted successfully');
      },
      error: (err) => console.error(err)
    });
  }
}
