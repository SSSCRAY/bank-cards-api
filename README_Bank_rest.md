# Bank Cards API
REST API для управления банковскими картами (переводы, блокировка, просмотр баланса).

## 🚀 Запуск через Docker
1. Склонируйте репозиторий:
   ```bash  
   git clone https://github.com/SSSCRAY/bank-cards-api.git  
   cd bank-cards-api  


---

### 📜 **2. OpenAPI-документация**
Создадим файл: [`docs/openapi.yaml`](https://github.com/SSSCRAY/bank-cards-api/tree/main/docs)
```yaml  
openapi: 3.0.0  
info:  
  title: Bank Cards API  
  version: 1.0.0  
  description: API для управления картами и переводами  

paths:  
  /api/cards/transfer:  
    post:  
      summary: Перевод средств между картами  
      requestBody:  
        content:  
          application/json:  
            schema:  
              $ref: '#/components/schemas/TransferRequest'  
      responses:  
        '200':  
          description: Успешный перевод  

components:  
  schemas:  
    TransferRequest:  
      type: object  
      properties:  
        fromCardId: { type: integer }  
        toCardId: { type: integer }  
        amount: { type: number, format: double }  