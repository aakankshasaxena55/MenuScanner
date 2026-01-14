import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MenuQR } from './menu-qr';

describe('MenuQR', () => {
  let component: MenuQR;
  let fixture: ComponentFixture<MenuQR>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MenuQR]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MenuQR);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
