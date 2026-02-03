import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Assunto } from './dto/assunto';
import { RespostaPaginada } from '../shared/dto/resposta-paginada';

@Injectable({
    providedIn: 'root'
})
export class AssuntoService {
    
    private apiUrl = environment.apiUrl + '/assunto';

    constructor(private httpClient: HttpClient) { }

    listar(pagina: number, listarTodos: boolean): Observable<RespostaPaginada<Assunto>> {
        const params = new HttpParams()
            .set('page', pagina)
            .set('size', '8')
            .set('listarTodos', listarTodos)
            .set('sort', 'descricao,asc');
    
        return this.httpClient.get<RespostaPaginada<Assunto>>(this.apiUrl, { params });
    }

    consultar(id: number): Observable<Assunto> {
        return this.httpClient.get<Assunto>(`${this.apiUrl}/${id}`);
    }

    incluir(assunto: Assunto): Observable<Assunto> {
        return this.httpClient.post<Assunto>(this.apiUrl, assunto);
    }

    alterar(id: number, assunto: Assunto): Observable<Assunto> {
        return this.httpClient.put<Assunto>(`${this.apiUrl}/${id}`, assunto);
    }

    excluir(id: number): Observable<void> {
        return this.httpClient.delete<void>(`${this.apiUrl}/${id}`);
    }
}