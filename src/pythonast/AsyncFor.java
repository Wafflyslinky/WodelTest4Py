/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Async For</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.AsyncFor#getTarget <em>Target</em>}</li>
 *   <li>{@link pythonast.AsyncFor#getIter <em>Iter</em>}</li>
 *   <li>{@link pythonast.AsyncFor#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.AsyncFor#getOrelse <em>Orelse</em>}</li>
 *   <li>{@link pythonast.AsyncFor#getType_comment <em>Type comment</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getAsyncFor()
 * @model
 * @generated
 */
public interface AsyncFor extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' containment reference.
	 * @see #setTarget(ExpressionBase)
	 * @see pythonast.PythonastPackage#getAsyncFor_Target()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getTarget();

	/**
	 * Sets the value of the '{@link pythonast.AsyncFor#getTarget <em>Target</em>}' containment reference.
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
	 * @see pythonast.PythonastPackage#getAsyncFor_Iter()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getIter();

	/**
	 * Sets the value of the '{@link pythonast.AsyncFor#getIter <em>Iter</em>}' containment reference.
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
	 * @see pythonast.PythonastPackage#getAsyncFor_Body()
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
	 * @see pythonast.PythonastPackage#getAsyncFor_Orelse()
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
	 * @see pythonast.PythonastPackage#getAsyncFor_Type_comment()
	 * @model
	 * @generated
	 */
	String getType_comment();

	/**
	 * Sets the value of the '{@link pythonast.AsyncFor#getType_comment <em>Type comment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type comment</em>' attribute.
	 * @see #getType_comment()
	 * @generated
	 */
	void setType_comment(String value);

} // AsyncFor
