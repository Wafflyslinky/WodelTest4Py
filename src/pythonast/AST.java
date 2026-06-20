/**
 */
package pythonast;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AST</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.AST#getLineno <em>Lineno</em>}</li>
 *   <li>{@link pythonast.AST#getCol_offset <em>Col offset</em>}</li>
 *   <li>{@link pythonast.AST#getEnd_lineno <em>End lineno</em>}</li>
 *   <li>{@link pythonast.AST#getEnd_col_offset <em>End col offset</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getAST()
 * @model abstract="true"
 * @generated
 */
public interface AST extends EObject {
	/**
	 * Returns the value of the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Lineno</em>' attribute.
	 * @see #setLineno(int)
	 * @see pythonast.PythonastPackage#getAST_Lineno()
	 * @model
	 * @generated
	 */
	int getLineno();

	/**
	 * Sets the value of the '{@link pythonast.AST#getLineno <em>Lineno</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Lineno</em>' attribute.
	 * @see #getLineno()
	 * @generated
	 */
	void setLineno(int value);

	/**
	 * Returns the value of the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Col offset</em>' attribute.
	 * @see #setCol_offset(int)
	 * @see pythonast.PythonastPackage#getAST_Col_offset()
	 * @model
	 * @generated
	 */
	int getCol_offset();

	/**
	 * Sets the value of the '{@link pythonast.AST#getCol_offset <em>Col offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Col offset</em>' attribute.
	 * @see #getCol_offset()
	 * @generated
	 */
	void setCol_offset(int value);

	/**
	 * Returns the value of the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>End lineno</em>' attribute.
	 * @see #setEnd_lineno(int)
	 * @see pythonast.PythonastPackage#getAST_End_lineno()
	 * @model
	 * @generated
	 */
	int getEnd_lineno();

	/**
	 * Sets the value of the '{@link pythonast.AST#getEnd_lineno <em>End lineno</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>End lineno</em>' attribute.
	 * @see #getEnd_lineno()
	 * @generated
	 */
	void setEnd_lineno(int value);

	/**
	 * Returns the value of the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>End col offset</em>' attribute.
	 * @see #setEnd_col_offset(int)
	 * @see pythonast.PythonastPackage#getAST_End_col_offset()
	 * @model
	 * @generated
	 */
	int getEnd_col_offset();

	/**
	 * Sets the value of the '{@link pythonast.AST#getEnd_col_offset <em>End col offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>End col offset</em>' attribute.
	 * @see #getEnd_col_offset()
	 * @generated
	 */
	void setEnd_col_offset(int value);

} // AST
