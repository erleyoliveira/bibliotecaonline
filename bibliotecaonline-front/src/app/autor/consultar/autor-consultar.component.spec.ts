import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AutorConsultarComponent } from './autor-consultar.component';

describe('AutorConsultarComponent', () => {
  let component: AutorConsultarComponent;
  let fixture: ComponentFixture<AutorConsultarComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ AutorConsultarComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AutorConsultarComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
