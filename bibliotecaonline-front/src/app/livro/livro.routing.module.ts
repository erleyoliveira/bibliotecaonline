import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LivroListarComponent } from './listar/livro-listar.component';
import { LivroIncluirComponent } from './incluir/livro-incluir.component';
import { LivroConsultarComponent } from './consultar/livro-consultar.component';

const routes: Routes = [
    { path: '', component: LivroListarComponent },
    { path: 'listar', component: LivroListarComponent },
    { path: 'incluir', component: LivroIncluirComponent },
    { path: ':id', component: LivroConsultarComponent }
];

@NgModule({
    imports: [RouterModule.forChild(routes)],
    exports: [RouterModule]
})
export class LivroRoutingModule { }