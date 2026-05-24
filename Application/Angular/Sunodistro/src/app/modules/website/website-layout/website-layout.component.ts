import { Component } from '@angular/core';
import { RouterModule } from "@angular/router";
import { WebsiteHeaderComponent } from '../pages/website-header/website-header.component';
import { FooterComponent } from '../pages/footer/footer.component';

@Component({
  selector: 'app-website-layout',
  imports: [RouterModule, WebsiteHeaderComponent, FooterComponent],
  templateUrl: './website-layout.component.html',
  styleUrl: './website-layout.component.css'
})
export class WebsiteLayoutComponent {

}
