# Diagrama UML- Sistema de Empresas

## Diagrama UML Contando con valores precargados

```
┌─────────────────────────────────────┐
│              Empresa                │
├─────────────────────────────────────┤
│ - nombre: String                    │
│ - fechaCreacion: String             │
│ - ventasDelMes: double              │
│ - numeroDeClientes: int             │
├─────────────────────────────────────┤
│ + Empresa(nombre, fecha, ventas,    │
│           clientes)                 │
│ + getNombre(): String               │
│ + getFechaCreacion(): String        │
│ + getVentasDelMes(): double         │
│ + getNumeroDeClientes(): int        │
│ + toString(): String                │
└─────────────────────────────────────┘
                    │
                    │ 1..*
                    ▼
┌─────────────────────────────────────┐
│        GestorEmpresas               │
├─────────────────────────────────────┤
│ - empresas: Object[][]              │
│ - contador: int                     │
│ - CAPACIDAD_MAXIMA: int             │
├─────────────────────────────────────┤
│ + GestorEmpresas()                  │
│ + agregarEmpresa(nombre, fecha,     │
│   ventas, clientes)                 │
│ + ordenarPorBurbuja(criterio,orden) │
│ + ordenarPorSeleccion(criterio,orden)│
│ + ordenarPorInsercion(criterio,orden)│
│ + mostrarEmpresas()                 │
│ + estaLlena(): boolean              │
│ + estaVacia(): boolean              │
└─────────────────────────────────────┘
                    │
                    │
                    ▼
┌─────────────────────────────────────┐
│             Main                    │
├─────────────────────────────────────┤
│ + main(args: String[])              │
│ + mostrarMenu()                     │
│ + cargarDatosIniciales(gestor)      │
└─────────────────────────────────────┘
                    │
                    │ <<uses>>
                    ▼
┌─────────────────────────────────────┐
│            Scanner                  │
│         <<primary>>                 │
└─────────────────────────────────────┘
```
