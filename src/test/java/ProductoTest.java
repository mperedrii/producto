import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.mperedrii.Producto;

public class ProductoTest {
    private String CE1 = "mesa"; // nombre
    private String CE2 = "";     // nombre
    private String CE3 = "";     // nombre
    private String CE4 = "";     // nombre
    private int CE5 = 5;         // stock
    private int CE6 = -1;        // stock
    private String CE7 = "A";    // categoria
    private String CE8 = "B";    // categoria
    private String CE9 = null;   // categoria

    @Test void CE_TC1() { assertTrue(new Producto(CE1, CE5, CE7).validarProducto()); }
    @Test void CE_TC2() { assertTrue(new Producto(CE1, CE5, CE8).validarProducto()); }
    @Test void CE_TC3() { assertFalse(new Producto(CE2, CE5, CE7).validarProducto()); }
    @Test void CE_TC4() { assertFalse(new Producto(CE3, CE5, CE8).validarProducto()); }
    @Test void CE_TC5() { assertFalse(new Producto(CE4, CE5, CE7).validarProducto()); }
    @Test void CE_TC6() { assertFalse(new Producto(CE1, CE6, CE8).validarProducto()); }
    @Test void CE_TC7() { assertFalse(new Producto(CE1, CE5, CE9).validarProducto()); }

    private String VL1 = "abc";         // nombre
    private String VL2 = "abcabcabca";  // nombre
    private String VL3 = "ab";          // nombre
    private String VL4 = "abcabcabcab"; // nombre
    private int VL5 = 0;                // stock
    private int VL6 = 1;                // stock
    private int VL7 = -1;               // stock
    private String VL8 = "A";           // categoria
    private String VL9 = "";            // categoria

    @Test void VL_TC1() { assertTrue(new Producto(VL1, VL5, VL8).validarProducto()); }
    @Test void VL_TC2() { assertTrue(new Producto(VL2, VL6, VL8).validarProducto()); }
    @Test void VL_TC3() { assertFalse(new Producto(VL3, VL5, VL8).validarProducto()); }
    @Test void VL_TC4() { assertFalse(new Producto(VL4, VL6, VL8).validarProducto()); }
    @Test void VL_TC5() { assertFalse(new Producto(VL1, VL7, VL8).validarProducto()); }
    @Test void VL_TC6() { assertFalse(new Producto(VL2, VL5, VL9).validarProducto()); }
}
