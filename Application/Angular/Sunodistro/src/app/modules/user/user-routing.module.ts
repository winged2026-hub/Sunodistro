import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { UserLayoutComponent } from './user-layout/user-layout.component';
import { NewReleaseComponent } from './pages/new-release/new-release.component';
import { ArtistsComponent } from './pages/artists/artists.component';
import { NewArtistComponent } from './pages/new-artist/new-artist.component';
import { LabelsComponent } from './pages/labels/labels.component';
import { NewLabelComponent } from './pages/new-label/new-label.component';
import { WalletComponent } from './pages/wallet/wallet.component';
import { ServicesComponent } from './pages/services/services.component';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { ReleasesComponent } from './pages/releases/releases.component';
import { authGuard } from '../../core/guards/auth.guard';
import { subscriptionGuard } from '../../core/guards/subscription.guard';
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
      { path: 'new-releases', component: NewReleaseComponent, canActivate: [authGuard] },
      { path: 'artists', component: ArtistsComponent, canActivate: [authGuard] },
      { path: 'new-artists', component: NewArtistComponent, canActivate: [authGuard] },
      { path: 'labels', component: LabelsComponent, canActivate: [authGuard] },
      { path: 'new-labels', component: NewLabelComponent, canActivate: [authGuard] },
      { path: 'wallet', component: WalletComponent, canActivate: [authGuard] },
      { path: 'services', component: ServicesComponent, canActivate: [authGuard] },
      { path: 'oac', component: OacComponent, canActivate: [authGuard] },
      { path: 'claim-release', component: ClaimReleaseComponent, canActivate: [authGuard]},
      { path: 'support', component: SupportTicketsComponent, canActivate: [authGuard]}
    ]
  },
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class UserRoutingModule { }
