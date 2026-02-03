import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AssuntoListarComponent } from './listar/assunto-listar.component';
import { AssuntoIncluirComponent } from './incluir/assunto-incluir.component';
import { AssuntoConsultarComponent } from './consultar/assunto-consultar.component';

const routes: Routes = [
    { path: '', component: AssuntoListarComponent },
    { path: 'listar', component: AssuntoListarComponent },
    { path: 'incluir', component: AssuntoIncluirComponent },
    { path: ':id', component: AssuntoConsultarComponent }
];

@NgModule({
    imports: [RouterModule.forChild(routes)],
    exports: [RouterModule]
})
export class AssuntoRoutingModule { }