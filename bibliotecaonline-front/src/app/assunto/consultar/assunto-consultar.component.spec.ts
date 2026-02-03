import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AssuntoConsultarComponent } from './assunto-consultar.component';

describe('AssuntoConsultarComponent', () => {
  let component: AssuntoConsultarComponent;
  let fixture: ComponentFixture<AssuntoConsultarComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ AssuntoConsultarComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AssuntoConsultarComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
