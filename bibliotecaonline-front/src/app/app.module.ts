import { LOCALE_ID, NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { CabecalhoComponent } from './cabecalho/cabecalho.component';
import { MenulateralComponent } from './menulateral/menulateral.component';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { AutorModule } from './autor/autor.module';
import { AssuntoModule } from './assunto/assunto.module';
import { HTTP_INTERCEPTORS, HttpClientModule } from '@angular/common/http';
import { LivroModule } from './livro/livro.module';
import { registerLocaleData } from '@angular/common';
import localePt from '@angular/common/locales/pt';
import { LoadingInterceptor } from './shared/components/loading/loading.interceptor';
import { LoadingComponent } from './shared/components/loading/loading.component';
import { MensagemComponent } from './shared/components/mensagem/mensgem.component';

registerLocaleData(localePt);

@NgModule({
  declarations: [
    AppComponent,
    CabecalhoComponent,
    MenulateralComponent,
    LoadingComponent,
    MensagemComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    NgbModule,
    LivroModule,
    AutorModule,
    AssuntoModule,
    HttpClientModule
  ],
  providers: [
    { provide: LOCALE_ID, useValue: 'pt-BR' },
    { provide: HTTP_INTERCEPTORS, useClass: LoadingInterceptor, multi: true }
  ],
  bootstrap: [AppComponent]
})
export class AppModule { }
