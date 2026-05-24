import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { UserLayoutComponent } from './user-layout/user-layout.component';
import { authGuard } from '../../core/guards/auth.guard';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { ReleasesComponent } from './pages/releases/releases.component';
import { ArtistsComponent } from './pages/artists/artists.component';
import { ServicesComponent } from './pages/services/services.component';
import { OacComponent } from './pages/oac/oac.component';
import { ClaimReleaseComponent } from './pages/claim-release/claim-release.component';
import { SupportTicketsComponent } from './pages/support-tickets/support-tickets.component';

const routes: Routes = [
  {
    path: '', component: UserLayoutComponent,
    children: [
      { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
      { path: 'dashboard', component: DashboardComponent, canActivate: [authGuard], },
      { path: 'releases', component: ReleasesComponent, canActivate: [authGuard] },
      // { path: 'new-releases', component: NewReleaseComponent, canActivate: [authGuard] },
      { path: 'artists', component: ArtistsComponent, canActivate: [authGuard] },
      // { path: 'new-artists', component: NewArtistComponent, canActivate: [authGuard] },
      // { path: 'wallet', component: WalletComponent, canActivate: [authGuard] },
      { path: 'services', component: ServicesComponent, canActivate: [authGuard] },
      { path: 'oac', component: OacComponent, canActivate: [authGuard] },
      { path: 'claim-release', component: ClaimReleaseComponent, canActivate: [authGuard] },
      { path: 'support', component: SupportTicketsComponent, canActivate: [authGuard] }

    ]
  },
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class AdminRoutingModule { }
