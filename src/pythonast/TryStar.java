/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Try Star</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.TryStar#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.TryStar#getHandlers <em>Handlers</em>}</li>
 *   <li>{@link pythonast.TryStar#getOrelse <em>Orelse</em>}</li>
 *   <li>{@link pythonast.TryStar#getFinalbody <em>Finalbody</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getTryStar()
 * @model
 * @generated
 */
public interface TryStar extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getTryStar_Body()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getBody();

	/**
	 * Returns the value of the '<em><b>Handlers</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExcepthandlerBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Handlers</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getTryStar_Handlers()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExcepthandlerBase> getHandlers();

	/**
	 * Returns the value of the '<em><b>Orelse</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Orelse</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getTryStar_Orelse()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getOrelse();

	/**
	 * Returns the value of the '<em><b>Finalbody</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Finalbody</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getTryStar_Finalbody()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getFinalbody();

} // TryStar
