import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AssuntoIncluirComponent } from './assunto-incluir.component';

describe('AssuntoIncluirComponent', () => {
  let component: AssuntoIncluirComponent;
  let fixture: ComponentFixture<AssuntoIncluirComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ AssuntoIncluirComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AssuntoIncluirComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
