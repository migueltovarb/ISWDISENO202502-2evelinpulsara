# 🚗 API de Gestión de Vehículos

API REST con Spring Boot que permite **crear, leer, actualizar y eliminar** vehículos (CRUD).

## 🛠 Tecnologías
- Java 17  
- Spring Boot 3.5.7  
- Spring Data JPA  
- H2 Database (en memoria)  
- Maven  

## 📥 Endpoints

| Método | URL | Ejemplo JSON |
|--------|-----|--------------|
| `GET` | `/api/vehiculos` | — |
| `POST` | `/api/vehiculos` | `{ "marca": "Toyota", "modelo": "Corolla", "anio": 2023, "placa": "ABC123" }` |
| `GET` | `/api/vehiculos/1` | — |
| `PUT` | `/api/vehiculos/1` | `{ "marca": "Toyota", "modelo": "Corolla", "anio": 2024, "placa": "XYZ789" }` |
| `DELETE` | `/api/vehiculos/1` | — |

> 🌐 **Puerto**: `8082`  
> 🧪 **Consola H2**: `http://localhost:8082/h2-console`