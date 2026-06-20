/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Call</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Call#getFunc <em>Func</em>}</li>
 *   <li>{@link pythonast.Call#getArgs <em>Args</em>}</li>
 *   <li>{@link pythonast.Call#getKeywords <em>Keywords</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getCall()
 * @model
 * @generated
 */
public interface Call extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Func</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Func</em>' containment reference.
	 * @see #setFunc(ExpressionBase)
	 * @see pythonast.PythonastPackage#getCall_Func()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getFunc();

	/**
	 * Sets the value of the '{@link pythonast.Call#getFunc <em>Func</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Func</em>' containment reference.
	 * @see #getFunc()
	 * @generated
	 */
	void setFunc(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Args</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Args</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getCall_Args()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getArgs();

	/**
	 * Returns the value of the '<em><b>Keywords</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Keyword}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Keywords</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getCall_Keywords()
	 * @model containment="true"
	 * @generated
	 */
	EList<Keyword> getKeywords();

} // Call
