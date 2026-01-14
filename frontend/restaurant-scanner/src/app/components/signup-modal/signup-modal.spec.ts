import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SignupModal } from './signup-modal';

describe('SignupModal', () => {
  let component: SignupModal;
  let fixture: ComponentFixture<SignupModal>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SignupModal]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SignupModal);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
