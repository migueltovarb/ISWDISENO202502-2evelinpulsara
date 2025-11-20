# 🚗 API de Gestión de Vehículos

API REST con Spring Boot y MongoDB Atlas que permite **crear, leer, actualizar y eliminar** vehículos (CRUD).

## 🛠 Tecnologías
- Java 17  
- Spring Boot 3.5.7  
- Spring Data MongoDB  
- Maven  
- MongoDB Atlas (Free Tier)

## 📥 Endpoints

| Método | URL | Ejemplo JSON |
|--------|-----|--------------|
| `GET` | `/api/vehiculos` | — |
| `GET` | `/api/vehiculos/1` | — |
| `POST` | `/api/vehiculos` | `{ "marca": "Toyota", "modelo": "Corolla", "anio": 2023, "placa": "ABC123" }` |
| `PUT` | `/api/vehiculos/1` | `{ "marca": "Toyota", "modelo": "Corolla", "anio": 2024, "placa": "XYZ789" }` |
| `DELETE` | `/api/vehiculos/1` | — |

> 🌐 **Puerto**: `8083`  
> 🧪 **Base de datos**: MongoDB Atlas (Free Tier)  
> 🌷 ** Url para postman**: http://localhost:8083
