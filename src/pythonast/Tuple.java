/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Tuple</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Tuple#getElts <em>Elts</em>}</li>
 *   <li>{@link pythonast.Tuple#getCtx <em>Ctx</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getTuple()
 * @model
 * @generated
 */
public interface Tuple extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Elts</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Elts</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getTuple_Elts()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getElts();

	/**
	 * Returns the value of the '<em><b>Ctx</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ctx</em>' containment reference.
	 * @see #setCtx(ExprContext)
	 * @see pythonast.PythonastPackage#getTuple_Ctx()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExprContext getCtx();

	/**
	 * Sets the value of the '{@link pythonast.Tuple#getCtx <em>Ctx</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ctx</em>' containment reference.
	 * @see #getCtx()
	 * @generated
	 */
	void setCtx(ExprContext value);

} // Tuple
