import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AutorIncluirComponent } from './autor-incluir.component';

describe('AutorIncluirComponent', () => {
  let component: AutorIncluirComponent;
  let fixture: ComponentFixture<AutorIncluirComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ AutorIncluirComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AutorIncluirComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
