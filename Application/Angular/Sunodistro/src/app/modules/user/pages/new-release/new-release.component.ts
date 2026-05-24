import { Component } from '@angular/core';
import { CommonModule, Location } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { UserService } from '../../../../core/services/user.service';
import { AuthService } from '../../../../core/services/auth.service';
import { Release, ReleaseType } from '../../../../core/models/release.model';
import { Track } from '../../../../core/models/track.model';

@Component({
  selector: 'app-new-release',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './new-release.component.html',
  styleUrl: './new-release.component.css'
})
export class NewReleaseComponent {

  // ✅ Tabs
  activeTab: string = 'basic';
  sliderPosition: string = 'translateX(0%)';

  // ✅ IMPORTANT (used in HTML)
  ReleaseType = ReleaseType;

  // ✅ Main Form Object
  form: any = {
    releaseTitle: '',
    upc: '',
    label: '',
    cLine: '',
    pLine: '',
    parentalAdvisory: false,
    releaseType: ReleaseType.SINGLE,
    releaseDate: '',
    artistId: null
  };

  // ✅ Tracks Array
  tracks: any[] = [this.createEmptyTrack()];

  // ✅ UI
  artists: any[] = [];
  selectedFile!: File;
  imagePreview: string | ArrayBuffer | null = null;

  expandedTrackIndex: number = 0;

  constructor(
    private location: Location,
    private userService: UserService,
    private authService: AuthService
  ) { }

  ngOnInit() {
    this.getUserArtists();
  }

  // =========================
  // ✅ HELPERS
  // =========================

  createEmptyTrack() {
    return {
      trackTitle: '',
      version: '',
      audioFile: null,
      aiSong: false,
      isrc: '',
      lyrics: '',
      producer: '',
      publisher: '',
      explicitLyrics: false,
      genre: '',
      musicMood: '',
      language: '',
      featuring: [],
      author: [],
      composers: []
    };
  }

  // =========================
  // ✅ TABS
  // =========================

  setTab(tab: string, index: number) {
    this.activeTab = tab;
    this.sliderPosition = `translateX(${index * 100}%)`;
  }

  // =========================
  // ✅ FETCH ARTISTS
  // =========================

  getUserArtists() {
    const user = this.authService.getUser();

    if (user?.data) {
      this.userService.getUserArtists(user.data.id).subscribe({
        next: (res: any) => {
          this.artists = res.data;
        },
        error: err => console.error(err)
      });
    }
  }

  // =========================
  // ✅ FILE HANDLING
  // =========================

  onFileSelected(event: any) {
    const file = event.target.files[0];

    if (file) {
      this.selectedFile = file;

      const reader = new FileReader();
      reader.onload = () => {
        this.imagePreview = reader.result;
      };
      reader.readAsDataURL(file);
    }
  }

  onAudioFileSelected(event: any, index: number) {
    const file = event.target.files[0];
    if (file) {
      this.tracks[index].audioFile = file;
    }
  }

  // =========================
  // ✅ TRACK MANAGEMENT
  // =========================

  addTrack() {
    this.tracks.push(this.createEmptyTrack());
  }

  removeTrack(index: number) {
    this.tracks.splice(index, 1);
  }

  onReleaseTypeChange() {
    if (this.form.releaseType === ReleaseType.SINGLE) {
      this.tracks = [this.tracks[0] || this.createEmptyTrack()];
    }
  }

  toggleTrack(index: number) {
    this.expandedTrackIndex =
      this.expandedTrackIndex === index ? -1 : index;
  }

  // =========================
  // ✅ SUBMIT
  // =========================

  submit() {

    if (!this.form.artistId) {
      alert('Please select artist');
      return;
    }

    const payload = {
      releaseTitle: this.form.releaseTitle,
      upc: this.form.upc,
      label: this.form.label,
      cLine: this.form.cLine,
      pLine: this.form.pLine,
      parentalAdvisory: this.form.parentalAdvisory,
      releaseType: this.form.releaseType,
      releaseDate: this.form.releaseDate,
      artistIds: [this.form.artistId],

      tracks: this.tracks.map((t, i) => ({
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
          ? t.featuring.map((a: any) => a.id || a)
          : [],

        authorIds: Array.isArray(t.author)
          ? t.author.map((a: any) => a.id || a)
          : [],

        composerIds: Array.isArray(t.composers)
          ? t.composers.map((a: any) => a.id || a)
          : []
      }))
    };

    const audioFiles = this.tracks.map(t => t.audioFile);

    this.userService.createRelease(
      this.form.artistId,
      payload,
      this.selectedFile,
      audioFiles
    ).subscribe({
      next: (res: any) => {
        console.log('SUCCESS', res);
        alert('Release Created Successfully');
      },
      error: err => {
        console.error(err);
        alert('Error creating release');
      }
    });
  }
}