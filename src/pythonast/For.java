/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>For</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.For#getTarget <em>Target</em>}</li>
 *   <li>{@link pythonast.For#getIter <em>Iter</em>}</li>
 *   <li>{@link pythonast.For#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.For#getOrelse <em>Orelse</em>}</li>
 *   <li>{@link pythonast.For#getType_comment <em>Type comment</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getFor()
 * @model
 * @generated
 */
public interface For extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' containment reference.
	 * @see #setTarget(ExpressionBase)
	 * @see pythonast.PythonastPackage#getFor_Target()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getTarget();

	/**
	 * Sets the value of the '{@link pythonast.For#getTarget <em>Target</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' containment reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Iter</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Iter</em>' containment reference.
	 * @see #setIter(ExpressionBase)
	 * @see pythonast.PythonastPackage#getFor_Iter()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getIter();

	/**
	 * Sets the value of the '{@link pythonast.For#getIter <em>Iter</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Iter</em>' containment reference.
	 * @see #getIter()
	 * @generated
	 */
	void setIter(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getFor_Body()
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
	 * @see pythonast.PythonastPackage#getFor_Orelse()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getOrelse();

	/**
	 * Returns the value of the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type comment</em>' attribute.
	 * @see #setType_comment(String)
	 * @see pythonast.PythonastPackage#getFor_Type_comment()
	 * @model
	 * @generated
	 */
	String getType_comment();

	/**
	 * Sets the value of the '{@link pythonast.For#getType_comment <em>Type comment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type comment</em>' attribute.
	 * @see #getType_comment()
	 * @generated
	 */
	void setType_comment(String value);

} // For
