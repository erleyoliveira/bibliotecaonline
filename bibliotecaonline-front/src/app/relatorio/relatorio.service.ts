import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';

@Injectable({
    providedIn: 'root'
})
export class RelatorioService {
    
    private apiUrl = environment.apiUrl + '/relatorio';

    constructor(private httpClient: HttpClient) { }

    exportarRelatorio(): Observable<Blob> {
        return this.httpClient.get(`${this.apiUrl}`, { responseType: 'blob' });
    }
}