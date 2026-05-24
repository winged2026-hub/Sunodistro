import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { UserService } from '../../../../core/services/user.service';
import { AuthService } from '../../../../core/services/auth.service';
import { ApiService } from '../../../../core/services/api.service';

@Component({
  selector: 'app-releases',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './releases.component.html',
  styleUrl: './releases.component.css'
})
export class ReleasesComponent implements OnInit {

  allReleases: any[] = [];
  filteredReleases: any[] = [];

  activeFilter: string = 'ALL';
  searchText: string = '';
  statusFilter: string = '';

  showModal = false;
  showTracksModal = false;

  isEdit = false;
  viewMode: 'grid' | 'table' = 'grid';

  form: any = {};
  selectedRelease: any = null;

  constructor(
    private router: Router,
    private userService: UserService,
    private authService: AuthService,
    private apiService: ApiService
  ) { }

  ngOnInit() {
    this.getAllReleases();
  }

  // =========================
  // NAVIGATION
  // =========================
  newRelease() {
    this.router.navigate(['/user/new-releases']);
  }

  // =========================
  // GET RELEASES
  // =========================
  getAllReleases() {
    const user = this.authService.getUser();

    if (!user?.data?.id) return;

    this.apiService.getAllReleases().subscribe({
      next: (res: any) => {
        console.log(res);
        
        this.allReleases = (res.data || res || []).map((r: any) => ({
          ...r,
          artist: r.artists?.[0] || { name: '' } // ✅ FIXED
        }));

        this.applyFilters();
      },
      error: (err) => console.error(err)
    });
  }

  // =========================
  // EDIT RELEASE
  // =========================
  editRelease(r: any) {

    this.selectedRelease = JSON.parse(JSON.stringify(r));

    this.form = {
      id: r.id,
      releaseTitle: r.releaseTitle,
      releaseDate: r.releaseDate,
      label: r.label,
      cLine: r.cLine,
      pLine: r.pLine,
      artworkFile: null,

      // ✅ FIX: ALWAYS define artist
      artist: r.artist || { name: '' },

      // ✅ FIX: ALWAYS define tracks array
      tracks: this.selectedRelease.tracks || []
    };

    this.isEdit = true;

    if (r.releaseType === 'SINGLE') {
      this.showModal = true;
    } else {
      this.showTracksModal = true;
    }
  }

  // =========================
  // EDIT TRACK
  // =========================
  editTrack(track: any) {
    this.form = {
      ...this.form,
      tracks: [track] // 👈 important: make it array
    };

    this.showTracksModal = false;
    this.showModal = true;
  }

  // =========================
  // BUILD PAYLOAD
  // =========================
  buildUpdatePayload() {

    const tracks = this.selectedRelease.tracks.map((t: any, i: number) => ({
      trackTitle: t.trackTitle,
      aiSong: t.aiSong,
      version: t.version,
      isrc: t.isrc,
      trackNumber: i + 1,
      lyrics: t.lyrics,
      producer: t.producer,
      publisher: t.publisher,
      explicitLyrics: t.explicitLyrics,
      genre: t.genre,
      musicMood: t.musicMood,
      language: t.language,

      featuringIds: Array.isArray(t.featuring)
        ? t.featuring.map((a: any) => a.id)
        : [],

      authorIds: Array.isArray(t.author)
        ? t.author.map((a: any) => a.id)
        : [],

      composerIds: Array.isArray(t.composers)
        ? t.composers.map((a: any) => a.id)
        : []
    }));

    return {
      releaseTitle: this.form.releaseTitle,
      label: this.form.label,
      cLine: this.form.cLine,
      pLine: this.form.pLine,
      releaseType: this.selectedRelease.releaseType,
      releaseDate: this.form.releaseDate,
      tracks: tracks
    };
  }

  // =========================
  // UPDATE RELEASE
  // =========================
  saveRelease() {

    const payload = {
      releaseTitle: this.form.releaseTitle,
      label: this.form.label,
      cLine: this.form.cLine,
      pLine: this.form.pLine,
      releaseType: this.selectedRelease.releaseType,
      releaseDate: this.form.releaseDate,

      tracks: (this.form.tracks || []).map((t: any, i: number) => ({
        trackTitle: t.trackTitle,
        version: t.version,
        isrc: t.isrc,
        trackNumber: i + 1,
        lyrics: t.lyrics,
        producer: t.producer,
        publisher: t.publisher,
        explicitLyrics: t.explicitLyrics,
        genre: t.genre,
        musicMood: t.musicMood,
        language: t.language,
        featuringIds: [],
        authorIds: [],
        composerIds: []
      }))
    };

    this.userService.updateRelease(
      this.form.id,
      payload,
      this.form.artworkFile
    ).subscribe({
      next: () => {
        alert('Updated successfully');
        this.getAllReleases();
        this.showModal = false;
      },
      error: err => console.error(err)
    });
  }

  // =========================
  // DELETE RELEASE
  // =========================
  deleteRelease(id: number) {
    if (!confirm('Delete this release?')) return;

    this.userService.deleteRelease(id).subscribe({
      next: () => {
        this.allReleases = this.allReleases.filter(r => r.id !== id);
        this.applyFilters();
        alert('Deleted successfully');
      },
      error: err => {
        console.error(err);
        alert('Delete failed');
      }
    });
  }

  // =========================
  // TRACK DELETE (BLOCKED)
  // =========================
  deleteTrack(index: number) {
    alert('Track deletion is not allowed after creation');
  }

  // =========================
  // UI HELPERS
  // =========================
  closeModal() {
    this.showModal = false;
  }

  toggleView() {
    this.viewMode = this.viewMode === 'grid' ? 'table' : 'grid';
  }

  filter(type: string) {
    this.activeFilter = type;
    this.applyFilters();
  }

  applyFilters() {
    this.filteredReleases = this.allReleases.filter(r => {

      const matchesType =
        this.activeFilter === 'ALL' || r.releaseType === this.activeFilter;

      const matchesSearch =
        !this.searchText ||
        r.releaseTitle?.toLowerCase().includes(this.searchText.toLowerCase());

      const matchesStatus =
        !this.statusFilter || r.status === this.statusFilter;

      return matchesType && matchesSearch && matchesStatus;
    });
  }

  viewTracks(release: any) {
    if (release.releaseType === 'SINGLE') return;
    this.selectedRelease = release;
    this.showTracksModal = true;
  }

  // =========================
  // FILE HANDLING
  // =========================
  onArtworkSelected(event: any) {
    const file = event.target.files[0];
    if (file) {
      this.form.artworkFile = file;
    }
  }
}