import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { UserService } from '../../../../core/services/user.service';
import { AuthService } from '../../../../core/services/auth.service';

@Component({
  selector: 'app-artists',
  imports: [CommonModule, FormsModule],
  templateUrl: './artists.component.html',
  styleUrl: './artists.component.css'
})
export class ArtistsComponent {

  artists: any[] = [];
  loading = false;

  showModal = false;
  isEdit = false;
  viewMode = 'grid';
  searchText = '';
  statusFilter = '';

  form: any = {};

  constructor(private router: Router, private userService: UserService, private authService: AuthService) { }

  ngOnInit() {
    this.getArtists();
  }



  newArtists() {
    this.router.navigate(['/user/new-artists']);
  }
  closeModal() {
    this.showModal = false;
  }

  toggleView() {
    this.viewMode = this.viewMode === 'grid' ? 'table' : 'grid';
  }

  filteredArtists() {
    return this.artists.filter(r =>
      r.name.toLowerCase().includes(this.searchText.toLowerCase()) &&
      (this.statusFilter ? r.status === this.statusFilter : true)
    );
  }



  getArtists() {
    const user = this.authService.getUser();
    if (!user) {
      console.error('User not found');
      return;
    }
    const userId = user.data.id;
    if (!userId) {
      console.error('User ID missing:', user);
      return;
    }
    this.loading = true;
    this.userService.getUserArtists(userId).subscribe({
      next: (res) => {
        // 👇 adjust based on your backend response structure
        this.artists = res.data;        
        this.loading = false;
      },
      error: (err) => {
        console.error('Error fetching artists:', err);
        this.loading = false;
      }
    });
  }

  editArtists(r: any) {
    this.form = { ...r };
    this.isEdit = true;
    this.showModal = true;
  }

  saveArtists() {
    if (this.isEdit) {
      const index = this.artists.findIndex(r => r.id === this.form.id);
      this.artists[index] = this.form;
    } else {
      this.form.id = Date.now();
      this.artists.push(this.form);
    }
    this.closeModal();
  }

  deleteArtists(id: number) {
    if (confirm('Delete this Artist?')) {
      this.artists = this.artists.filter(r => r.id !== id);
    }
  }




}
