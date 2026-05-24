import { Component } from '@angular/core';
import { RouterModule } from "@angular/router";
import { SidebarComponent } from '../sidebar/sidebar.component';
import { HeaderComponent } from '../header/header.component';

@Component({
  selector: 'app-user-layout',
  imports: [SidebarComponent, HeaderComponent, RouterModule],
  templateUrl: './user-layout.component.html',
  styleUrl: './user-layout.component.css'
})
export class UserLayoutComponent {

}
