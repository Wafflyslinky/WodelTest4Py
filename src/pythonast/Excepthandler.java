/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Excepthandler</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Excepthandler#getType <em>Type</em>}</li>
 *   <li>{@link pythonast.Excepthandler#getAlias <em>Alias</em>}</li>
 *   <li>{@link pythonast.Excepthandler#getBody <em>Body</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getExcepthandler()
 * @model
 * @generated
 */
public interface Excepthandler extends ExcepthandlerBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Type</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' containment reference.
	 * @see #setType(ExpressionBase)
	 * @see pythonast.PythonastPackage#getExcepthandler_Type()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getType();

	/**
	 * Sets the value of the '{@link pythonast.Excepthandler#getType <em>Type</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' containment reference.
	 * @see #getType()
	 * @generated
	 */
	void setType(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Alias</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Alias</em>' attribute.
	 * @see #setAlias(String)
	 * @see pythonast.PythonastPackage#getExcepthandler_Alias()
	 * @model
	 * @generated
	 */
	String getAlias();

	/**
	 * Sets the value of the '{@link pythonast.Excepthandler#getAlias <em>Alias</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Alias</em>' attribute.
	 * @see #getAlias()
	 * @generated
	 */
	void setAlias(String value);

	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getExcepthandler_Body()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getBody();

} // Excepthandler
