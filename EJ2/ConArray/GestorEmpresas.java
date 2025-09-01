public class GestorEmpresas {
    private Empresa[] empresas;

    public GestorEmpresas(Empresa[] empresas) {
        this.empresas = empresas;
    }

    public void mostrarEmpresas() {
        System.out.printf("%-25s %-12s %-12s %-6s\n", "Nombre", "Fecha", "Ventas", "Clientes");
        for (Empresa e : empresas) {
            System.out.println(e);
        }
    }

    private int comparar(Empresa a, Empresa b, int atributo) {
        switch (atributo) {
            case 1: return a.getNombre().compareToIgnoreCase(b.getNombre());
            case 2: return a.getFechaCreacion().compareTo(b.getFechaCreacion());
            case 3: return Double.compare(a.getVentasMes(), b.getVentasMes());
            case 4: return Integer.compare(a.getNumClientes(), b.getNumClientes());
        }
        return 0;
    }

    public void ordenarBurbuja(int atributo, int orden) {
        int n = empresas.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                int cmp = comparar(empresas[j], empresas[j + 1], atributo);
                if ((orden == 1 && cmp > 0) || (orden == 2 && cmp < 0)) {
                    Empresa temp = empresas[j];
                    empresas[j] = empresas[j + 1];
                    empresas[j + 1] = temp;
                }
            }
        }
    }

    public void ordenarSeleccion(int atributo, int orden) {
        int n = empresas.length;
        for (int i = 0; i < n - 1; i++) {
            int idx = i;
            for (int j = i + 1; j < n; j++) {
                int cmp = comparar(empresas[j], empresas[idx], atributo);
                if ((orden == 1 && cmp < 0) || (orden == 2 && cmp > 0)) {
                    idx = j;
                }
            }
            Empresa temp = empresas[idx];
            empresas[idx] = empresas[i];
            empresas[i] = temp;
        }
    }

    public void ordenarInsercion(int atributo, int orden) {
        int n = empresas.length;
        for (int i = 1; i < n; i++) {
            Empresa key = empresas[i];
            int j = i - 1;
            while (j >= 0) {
                int cmp = comparar(empresas[j], key, atributo);
                if ((orden == 1 && cmp > 0) || (orden == 2 && cmp < 0)) {
                    empresas[j + 1] = empresas[j];
                    j--;
                } else {
                    break;
                }
            }
            empresas[j + 1] = key;
        }
    }
}
