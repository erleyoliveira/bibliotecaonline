import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Autor } from './dto/autor';
import { environment } from '../../environments/environment';
import { RespostaPaginada } from '../shared/dto/resposta-paginada';

@Injectable({
    providedIn: 'root'
})
export class AutorService {
    
    private apiUrl = environment.apiUrl + '/autor';

    constructor(private httpClient: HttpClient) { }

    listar(pagina: number, listarTodos: boolean): Observable<RespostaPaginada<Autor>> {
        const params = new HttpParams()
            .set('page', pagina)
            .set('size', '8')
            .set('listarTodos', listarTodos)
            .set('sort', 'nome,asc');
        
        return this.httpClient.get<RespostaPaginada<Autor>>(this.apiUrl, { params });
    }

    consultar(id: number): Observable<Autor> {
        return this.httpClient.get<Autor>(`${this.apiUrl}/${id}`);
    }

    incluir(autor: Autor): Observable<Autor> {
        return this.httpClient.post<Autor>(this.apiUrl, autor);
    }

    alterar(id: number, autor: Autor): Observable<Autor> {
        return this.httpClient.put<Autor>(`${this.apiUrl}/${id}`, autor);
    }

    excluir(id: number): Observable<void> {
        return this.httpClient.delete<void>(`${this.apiUrl}/${id}`);
    }
}