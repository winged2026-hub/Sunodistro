import { Component } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../../core/services/auth.service';
import { CommonModule } from '@angular/common';

@Component({
  standalone: true,
  selector: 'app-login',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {

  isLoginMode = true;

  email = '';
  password = '';
  firstName = '';
  lastName = '';

  showPassword = false;

  constructor(private authService: AuthService, private router: Router) { }

  toggleMode() {
    this.isLoginMode = !this.isLoginMode;
  }

  togglePassword() {
    this.showPassword = !this.showPassword;
  }

  imageFile!: File;
  imagePreview: string | ArrayBuffer | null = null;

  onFileSelect(event: any) {
    const file = event.target.files[0];

    if (!file) return;

    this.imageFile = file;

    // Preview
    const reader = new FileReader();
    reader.onload = () => {
      this.imagePreview = reader.result;
    };
    reader.readAsDataURL(file);
  }

  login() {
    this.authService.login({ email: this.email, password: this.password }).subscribe({
      next: (res: any) => {
        console.log('Login successful', res);

        // 1. Save token
        this.authService.saveToken(res.jwtToken);
        // 2. Fetch user using userId from response
        this.authService.getUserById(res.userId).subscribe({
          next: (user) => {
            // 3. Store user globally
            this.authService.setUser(user);
            console.log('User loaded:', user);
            const hasPlan = user?.data?.subscriptionActive;
            if (hasPlan) {
              this.router.navigate(['/user/dashboard']);
            } else {
              this.router.navigate(['/pricing-plans']);
            }
          }
        });
      },
      error: (err) => console.error(err)
    });
  }


  register() {
    const payload = {
      firstName: this.firstName,
      lastName: this.lastName,
      email: this.email,
      password: this.password
    };
    this.authService.register(payload, this.imageFile)
      .subscribe({
        next: (res) => {
          console.log('Registered successfully', res);
          // switch to login mode
          this.toggleMode();
          // optional: auto-fill email
          this.password = '';
        },
        error: (err) => {
          console.error(err);
        }
      });
  }
}