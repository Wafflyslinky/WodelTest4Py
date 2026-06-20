/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Raise</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Raise#getExc <em>Exc</em>}</li>
 *   <li>{@link pythonast.Raise#getCause <em>Cause</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getRaise()
 * @model
 * @generated
 */
public interface Raise extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Exc</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Exc</em>' containment reference.
	 * @see #setExc(ExpressionBase)
	 * @see pythonast.PythonastPackage#getRaise_Exc()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getExc();

	/**
	 * Sets the value of the '{@link pythonast.Raise#getExc <em>Exc</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Exc</em>' containment reference.
	 * @see #getExc()
	 * @generated
	 */
	void setExc(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Cause</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cause</em>' containment reference.
	 * @see #setCause(ExpressionBase)
	 * @see pythonast.PythonastPackage#getRaise_Cause()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getCause();

	/**
	 * Sets the value of the '{@link pythonast.Raise#getCause <em>Cause</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cause</em>' containment reference.
	 * @see #getCause()
	 * @generated
	 */
	void setCause(ExpressionBase value);

} // Raise
