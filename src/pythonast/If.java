/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>If</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.If#getTest <em>Test</em>}</li>
 *   <li>{@link pythonast.If#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.If#getOrelse <em>Orelse</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getIf()
 * @model
 * @generated
 */
public interface If extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Test</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Test</em>' containment reference.
	 * @see #setTest(ExpressionBase)
	 * @see pythonast.PythonastPackage#getIf_Test()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getTest();

	/**
	 * Sets the value of the '{@link pythonast.If#getTest <em>Test</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Test</em>' containment reference.
	 * @see #getTest()
	 * @generated
	 */
	void setTest(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getIf_Body()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getBody();

	/**
	 * Returns the value of the '<em><b>Orelse</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Orelse</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getIf_Orelse()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getOrelse();

} // If
