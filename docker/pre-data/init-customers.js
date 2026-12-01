// Precarga de clientes de prueba para el contenedor de MongoDB.
//
// MongoDB ejecuta los scripts de /docker-entrypoint-initdb.d SOLO la primera vez,
// cuando el volumen de datos está vacío. Para volver a cargarlos:
//   docker compose down -v && docker compose up
//
// Los userId son los mismos del servicio /pedidos, y "orders" ya trae sus orderRef,
//  CustomerDocument: _id = userId.

const database = db.getSiblingDB('liverpool_orders');
const now = new Date();

database.customers.insertMany([
    {
        _id: '75c97531-abf5-4524-8107-90aa48d08efc',
        firstName: 'María',
        paternalLastName: 'González',
        maternalLastName: 'López',
        email: 'maria.gonzalez@example.com',
        shippingAddress: {
            street: 'Av. Vasco de Quiroga',
            exteriorNumber: '3800',
            interiorNumber: 'Depto 4B',
            neighborhood: 'Santa Fe',
            city: 'Cuajimalpa de Morelos',
            state: 'Ciudad de México',
            zipCode: '05348',
            country: 'México',
            references: 'Frente al centro comercial'
        },
        orders: ['3010091676', '30100916760987', '632005897'],
        createdAt: now,
        updatedAt: now
    },
    {
        _id: 'aa2ae8bf-6b32-45dc-bb69-14e899bd8fed',
        firstName: 'José',
        paternalLastName: 'Hernández',
        maternalLastName: 'Martínez',
        email: 'jose.hernandez@example.com',
        shippingAddress: {
            street: 'Blvd. Solidaridad Las Torres',
            exteriorNumber: '1235',
            interiorNumber: null,
            neighborhood: 'Santa Ana Tlapaltitlán',
            city: 'Toluca',
            state: 'Estado de México',
            zipCode: '50160',
            country: 'México',
            references: null
        },
        orders: ['20251216366900020031'],
        createdAt: now,
        updatedAt: now
    },
    {
        _id: 'b446eb39-84fc-46e2-923b-91771d806c38',
        firstName: 'Ana',
        paternalLastName: 'Ramírez',
        maternalLastName: 'Torres',
        email: 'ana.ramirez@example.com',
        shippingAddress: null,
        orders: ['20251208711700070401'],
        createdAt: now,
        updatedAt: now
    },
    {
        _id: '93a5c099-3bbe-4718-8a0a-2e1bae0e08c8',
        firstName: 'Luis',
        paternalLastName: 'Pérez',
        maternalLastName: 'Sánchez',
        email: 'luis.perez@example.com',
        shippingAddress: {
            street: 'Blvd. del Niño Poblano',
            exteriorNumber: '2510',
            interiorNumber: null,
            neighborhood: 'Reserva Territorial Atlixcáyotl',
            city: 'San Andrés Cholula',
            state: 'Puebla',
            zipCode: '72197',
            country: 'México',
            references: 'Entrada por estacionamiento norte'
        },
        orders: ['20251208711600070401'],
        createdAt: now,
        updatedAt: now
    },
    {
        _id: 'f6ec8262-7017-4532-a382-70c86e7844fc',
        firstName: 'Sofía',
        paternalLastName: 'Castillo',
        maternalLastName: 'Flores',
        email: 'sofia.castillo@example.com',
        shippingAddress: {
            street: 'Calzada Zavaleta',
            exteriorNumber: '3922',
            interiorNumber: '12',
            neighborhood: 'Santa Cruz Buenavista',
            city: 'Puebla',
            state: 'Puebla',
            zipCode: '72150',
            country: 'México',
            references: null
        },
        orders: ['4550129455'],
        createdAt: now,
        updatedAt: now
    }
]);

// Mismo índice que declara CustomerDocument (@Indexed email).
database.customers.createIndex({ email: 1 });

print(`Clientes precargados: ${database.customers.countDocuments()}`);