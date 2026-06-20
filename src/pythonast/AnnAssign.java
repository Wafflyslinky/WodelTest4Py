/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Ann Assign</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.AnnAssign#getTarget <em>Target</em>}</li>
 *   <li>{@link pythonast.AnnAssign#getAnnotation <em>Annotation</em>}</li>
 *   <li>{@link pythonast.AnnAssign#getValue <em>Value</em>}</li>
 *   <li>{@link pythonast.AnnAssign#getSimple <em>Simple</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getAnnAssign()
 * @model
 * @generated
 */
public interface AnnAssign extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' containment reference.
	 * @see #setTarget(ExpressionBase)
	 * @see pythonast.PythonastPackage#getAnnAssign_Target()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getTarget();

	/**
	 * Sets the value of the '{@link pythonast.AnnAssign#getTarget <em>Target</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' containment reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Annotation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Annotation</em>' containment reference.
	 * @see #setAnnotation(ExpressionBase)
	 * @see pythonast.PythonastPackage#getAnnAssign_Annotation()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getAnnotation();

	/**
	 * Sets the value of the '{@link pythonast.AnnAssign#getAnnotation <em>Annotation</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Annotation</em>' containment reference.
	 * @see #getAnnotation()
	 * @generated
	 */
	void setAnnotation(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' containment reference.
	 * @see #setValue(ExpressionBase)
	 * @see pythonast.PythonastPackage#getAnnAssign_Value()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getValue();

	/**
	 * Sets the value of the '{@link pythonast.AnnAssign#getValue <em>Value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' containment reference.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Simple</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Simple</em>' attribute.
	 * @see #setSimple(int)
	 * @see pythonast.PythonastPackage#getAnnAssign_Simple()
	 * @model required="true"
	 * @generated
	 */
	int getSimple();

	/**
	 * Sets the value of the '{@link pythonast.AnnAssign#getSimple <em>Simple</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Simple</em>' attribute.
	 * @see #getSimple()
	 * @generated
	 */
	void setSimple(int value);

} // AnnAssign
