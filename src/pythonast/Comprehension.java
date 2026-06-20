/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Comprehension</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Comprehension#getTarget <em>Target</em>}</li>
 *   <li>{@link pythonast.Comprehension#getIter <em>Iter</em>}</li>
 *   <li>{@link pythonast.Comprehension#getIfs <em>Ifs</em>}</li>
 *   <li>{@link pythonast.Comprehension#getIs_async <em>Is async</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getComprehension()
 * @model
 * @generated
 */
public interface Comprehension extends AST, NamedElement {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' containment reference.
	 * @see #setTarget(ExpressionBase)
	 * @see pythonast.PythonastPackage#getComprehension_Target()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getTarget();

	/**
	 * Sets the value of the '{@link pythonast.Comprehension#getTarget <em>Target</em>}' containment reference.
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
	 * @see pythonast.PythonastPackage#getComprehension_Iter()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getIter();

	/**
	 * Sets the value of the '{@link pythonast.Comprehension#getIter <em>Iter</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Iter</em>' containment reference.
	 * @see #getIter()
	 * @generated
	 */
	void setIter(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Ifs</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ifs</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getComprehension_Ifs()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getIfs();

	/**
	 * Returns the value of the '<em><b>Is async</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Is async</em>' attribute.
	 * @see #setIs_async(int)
	 * @see pythonast.PythonastPackage#getComprehension_Is_async()
	 * @model required="true"
	 * @generated
	 */
	int getIs_async();

	/**
	 * Sets the value of the '{@link pythonast.Comprehension#getIs_async <em>Is async</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Is async</em>' attribute.
	 * @see #getIs_async()
	 * @generated
	 */
	void setIs_async(int value);

} // Comprehension
