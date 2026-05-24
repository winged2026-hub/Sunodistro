import { Component } from '@angular/core';
import { RouterLink } from "@angular/router";
import { AdminService } from '../../../../core/services/admin.service';
import { AuthService } from '../../../../core/services/auth.service';
import { UserService } from '../../../../core/services/user.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-home',
  imports: [ CommonModule, RouterLink],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent {
  heroVideoUrl: string = 'home/1630-148614385_medium.mp4';

  plans: any;

  constructor(private adminService: AdminService, private authService: AuthService, private userService: UserService) { }

  ngOnInit() {
    this.getPricingPlans();
  }

  getPricingPlans() {
    this.adminService.getPricingPlans().subscribe({
      next: (res) => {
        this.plans = res.data;
        console.log(this.plans);
      },
      error: (err) => {
        console.error('Error fetching Pricing Plans:', err);
      }
    });
  }


  subscribe(planId: number) {
    const user = this.authService.getUser();
    if (!user) {
      alert('Please login first');
      return;
    }
    this.userService.subscribeUser(user.data.id, planId)
      .subscribe({
        next: (res) => {
          console.log('Subscribed successfully', res);
          alert('Subscription successful!');
        },
        error: (err) => {
          console.error(err);
          alert('Subscription failed');
        }
      });
  }
}
