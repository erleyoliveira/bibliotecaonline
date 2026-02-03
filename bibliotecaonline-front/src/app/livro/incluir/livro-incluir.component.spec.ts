import { ComponentFixture, TestBed } from '@angular/core/testing';

import { LivroIncluirComponent } from './livro-incluir.component';

describe('LivroIncluirComponent', () => {
  let component: LivroIncluirComponent;
  let fixture: ComponentFixture<LivroIncluirComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ LivroIncluirComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(LivroIncluirComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
