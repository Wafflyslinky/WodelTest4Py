/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>List</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.List#getElts <em>Elts</em>}</li>
 *   <li>{@link pythonast.List#getCtx <em>Ctx</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getList()
 * @model
 * @generated
 */
public interface List extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Elts</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Elts</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getList_Elts()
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
	 * @see pythonast.PythonastPackage#getList_Ctx()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExprContext getCtx();

	/**
	 * Sets the value of the '{@link pythonast.List#getCtx <em>Ctx</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ctx</em>' containment reference.
	 * @see #getCtx()
	 * @generated
	 */
	void setCtx(ExprContext value);

} // List
