import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { LivroRoutingModule } from './livro.routing.module';
import { LivroListarComponent } from './listar/livro-listar.component';
import { LivroIncluirComponent } from './incluir/livro-incluir.component';
import { LivroConsultarComponent } from './consultar/livro-consultar.component';
import { ReactiveFormsModule } from '@angular/forms';
import { SharedModule } from '../shared/shared.module';
import { NgSelectModule } from '@ng-select/ng-select';
import { provideNgxMask, IConfig, NgxMaskDirective } from 'ngx-mask';
import { CurrencyMaskModule } from 'ng2-currency-mask';

const maskConfig: Partial<IConfig> = {
  validation: false,
  dropSpecialCharacters: true
};

@NgModule({
    declarations: [
        LivroListarComponent,
        LivroIncluirComponent,
        LivroConsultarComponent
    ],
    imports: [
        CommonModule,
        LivroRoutingModule,
        ReactiveFormsModule,
        SharedModule,
        NgSelectModule,
        NgxMaskDirective,
        CurrencyMaskModule
    ],
    providers: [
      provideNgxMask(() => maskConfig)
    ]
})
export class LivroModule { }