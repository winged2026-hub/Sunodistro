import { ComponentFixture, TestBed } from '@angular/core/testing';

import { OacComponent } from './oac.component';

describe('OacComponent', () => {
  let component: OacComponent;
  let fixture: ComponentFixture<OacComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [OacComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(OacComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
