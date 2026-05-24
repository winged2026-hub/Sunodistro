import { Component } from '@angular/core';
import { CommonModule, Location } from '@angular/common';
import { FormBuilder, FormGroup, FormArray, Validators, ReactiveFormsModule } from '@angular/forms';
import { AuthService } from '../../../../core/services/auth.service';
import { UserService } from '../../../../core/services/user.service';

@Component({
  selector: 'app-new-artist',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './new-artist.component.html',
  styleUrl: './new-artist.component.css'
})
export class NewArtistComponent {

  artistForm: FormGroup;

  constructor(private location: Location, private fb: FormBuilder, private userService: UserService, private authService: AuthService) {
    this.artistForm = this.fb.group({
      name: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      imageUrl: [''],
      links: this.fb.array([
        this.createLink() // initial one
      ])
    });
  }

  selectedFile!: File;
  imagePreview: string | ArrayBuffer | null = null;

  onFileSelected(event: any) {
    const file = event.target.files[0];

    if (file) {
      this.selectedFile = file; // ✅ store file separately

      const reader = new FileReader();
      reader.onload = () => {
        this.imagePreview = reader.result;
      };
      reader.readAsDataURL(file);
    }
  }

  // 🔗 Create single link group
  createLink(): FormGroup {
    return this.fb.group({
      name: [''],
      link: ['']
    });
  }

  // 🔗 Get links array
  get links(): FormArray {
    return this.artistForm.get('links') as FormArray;
  }

  // ➕ Add new link
  addLink() {
    this.links.push(this.createLink());
  }

  // ❌ Remove link
  removeLink(index: number) {
    this.links.removeAt(index);
  }

  // 🚀 Submit
  submit() {
    const user = this.authService.getUser();
    if (!user) {
      console.error('User not found');
      return;
    }
    const userId = user.data.id; // 👈 adjust if it's user.userId
    // Prepare clean payload (without file)
    const artistData = {
      name: this.artistForm.value.name,
      email: this.artistForm.value.email,
      links: this.artistForm.value.links
    };
    console.log(userId, artistData, this.selectedFile);
    this.userService.createArtist(userId, artistData, this.selectedFile)
      .subscribe({
        next: (res) => {
          console.log('Artist created successfully', res);
          // Optional: reset form
          this.artistForm.reset();
          this.links.clear();
          this.addLink();
          this.imagePreview = null;
        },
        error: (err) => {
          alert(err.error.message);
          console.error('Error creating artist', err);
        }
      });
  }
}