import { Component, HostListener } from '@angular/core';
import { Router, RouterLink, RouterLinkActive } from '@angular/router';
import { AuthService } from '../../../../core/services/auth.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-website-header',
  imports: [CommonModule, RouterLink, RouterLinkActive],
  templateUrl: './website-header.component.html',
  styleUrl: './website-header.component.css'
})
export class WebsiteHeaderComponent {
  user: any;
  showDropdown = false;
  mobileOpen = false;

  constructor(public authService: AuthService, private router: Router) {}

  ngOnInit() {
    this.user = this.authService.getUser();

    this.authService.user$.subscribe(u => {
      this.user = u;
    });
  }

  toggleDropdown(event: Event) {
    event.stopPropagation(); // ✅ prevent close
    this.showDropdown = !this.showDropdown;
  }

  toggleMobileMenu() {
    this.mobileOpen = !this.mobileOpen;
    document.body.style.overflow = this.mobileOpen ? 'hidden' : 'auto'; // ✅ lock scroll
  }

  logout() {
    this.authService.logout();
    this.router.navigate(['/login']);
  }

  // ✅ CLOSE on outside click
  @HostListener('document:click')
  closeAll() {
    this.showDropdown = false;
  }
}
