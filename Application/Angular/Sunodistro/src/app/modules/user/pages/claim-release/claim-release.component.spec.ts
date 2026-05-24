import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClaimReleaseComponent } from './claim-release.component';

describe('ClaimReleaseComponent', () => {
  let component: ClaimReleaseComponent;
  let fixture: ComponentFixture<ClaimReleaseComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ClaimReleaseComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClaimReleaseComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
