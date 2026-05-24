import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../services/auth.service';
import { UserService } from '../services/user.service';
import { map, catchError, of } from 'rxjs';

export const subscriptionGuard: CanActivateFn = () => {

  const router = inject(Router);
  const authService = inject(AuthService);
  const userService = inject(UserService);

  const user = authService.getUser();

  if (!user?.data?.id) {
    router.navigate(['/login']);
    return false;
  }

  // ✅ CALL SUBSCRIPTION API (NOT USER API)
  return userService.getSubscription(user.data.id).pipe(
    map((res: any) => {

      if (res?.active) {
        return true;
      }

      router.navigate(['/pricing-plans']);
      return false;
    }),
    catchError(() => {
      router.navigate(['/pricing-plans']);
      return of(false);
    })
  );
};