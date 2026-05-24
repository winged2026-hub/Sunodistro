import { Routes } from '@angular/router';

export const routes: Routes = [
    {
        path: '',
        loadChildren: () =>
            import('./modules/website/website.module').then(m => m.WebsiteModule),
    },
    {
        path: 'user',
        loadChildren: () =>
            import('./modules/user/user.module').then(m => m.UserModule),
    },
    {
        path: 'admin',
        loadChildren: () =>
            import('./modules/admin/admin.module').then(m => m.AdminModule),
    },

];
