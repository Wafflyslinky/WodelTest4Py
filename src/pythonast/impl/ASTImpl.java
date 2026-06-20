/**
 */
package pythonast.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import pythonast.AST;
import pythonast.PythonastPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AST</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.ASTImpl#getLineno <em>Lineno</em>}</li>
 *   <li>{@link pythonast.impl.ASTImpl#getCol_offset <em>Col offset</em>}</li>
 *   <li>{@link pythonast.impl.ASTImpl#getEnd_lineno <em>End lineno</em>}</li>
 *   <li>{@link pythonast.impl.ASTImpl#getEnd_col_offset <em>End col offset</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class ASTImpl extends MinimalEObjectImpl.Container implements AST {
	/**
	 * The default value of the '{@link #getLineno() <em>Lineno</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLineno()
	 * @generated
	 * @ordered
	 */
	protected static final int LINENO_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getLineno() <em>Lineno</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLineno()
	 * @generated
	 * @ordered
	 */
	protected int lineno = LINENO_EDEFAULT;

	/**
	 * The default value of the '{@link #getCol_offset() <em>Col offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCol_offset()
	 * @generated
	 * @ordered
	 */
	protected static final int COL_OFFSET_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getCol_offset() <em>Col offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCol_offset()
	 * @generated
	 * @ordered
	 */
	protected int col_offset = COL_OFFSET_EDEFAULT;

	/**
	 * The default value of the '{@link #getEnd_lineno() <em>End lineno</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnd_lineno()
	 * @generated
	 * @ordered
	 */
	protected static final int END_LINENO_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getEnd_lineno() <em>End lineno</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnd_lineno()
	 * @generated
	 * @ordered
	 */
	protected int end_lineno = END_LINENO_EDEFAULT;

	/**
	 * The default value of the '{@link #getEnd_col_offset() <em>End col offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnd_col_offset()
	 * @generated
	 * @ordered
	 */
	protected static final int END_COL_OFFSET_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getEnd_col_offset() <em>End col offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnd_col_offset()
	 * @generated
	 * @ordered
	 */
	protected int end_col_offset = END_COL_OFFSET_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ASTImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getAST();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getLineno() {
		return lineno;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLineno(int newLineno) {
		int oldLineno = lineno;
		lineno = newLineno;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.AST__LINENO, oldLineno, lineno));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getCol_offset() {
		return col_offset;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCol_offset(int newCol_offset) {
		int oldCol_offset = col_offset;
		col_offset = newCol_offset;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.AST__COL_OFFSET, oldCol_offset, col_offset));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getEnd_lineno() {
		return end_lineno;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEnd_lineno(int newEnd_lineno) {
		int oldEnd_lineno = end_lineno;
		end_lineno = newEnd_lineno;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.AST__END_LINENO, oldEnd_lineno, end_lineno));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getEnd_col_offset() {
		return end_col_offset;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEnd_col_offset(int newEnd_col_offset) {
		int oldEnd_col_offset = end_col_offset;
		end_col_offset = newEnd_col_offset;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.AST__END_COL_OFFSET, oldEnd_col_offset, end_col_offset));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case PythonastPackage.AST__LINENO:
				return getLineno();
			case PythonastPackage.AST__COL_OFFSET:
				return getCol_offset();
			case PythonastPackage.AST__END_LINENO:
				return getEnd_lineno();
			case PythonastPackage.AST__END_COL_OFFSET:
				return getEnd_col_offset();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case PythonastPackage.AST__LINENO:
				setLineno((Integer)newValue);
				return;
			case PythonastPackage.AST__COL_OFFSET:
				setCol_offset((Integer)newValue);
				return;
			case PythonastPackage.AST__END_LINENO:
				setEnd_lineno((Integer)newValue);
				return;
			case PythonastPackage.AST__END_COL_OFFSET:
				setEnd_col_offset((Integer)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case PythonastPackage.AST__LINENO:
				setLineno(LINENO_EDEFAULT);
				return;
			case PythonastPackage.AST__COL_OFFSET:
				setCol_offset(COL_OFFSET_EDEFAULT);
				return;
			case PythonastPackage.AST__END_LINENO:
				setEnd_lineno(END_LINENO_EDEFAULT);
				return;
			case PythonastPackage.AST__END_COL_OFFSET:
				setEnd_col_offset(END_COL_OFFSET_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case PythonastPackage.AST__LINENO:
				return lineno != LINENO_EDEFAULT;
			case PythonastPackage.AST__COL_OFFSET:
				return col_offset != COL_OFFSET_EDEFAULT;
			case PythonastPackage.AST__END_LINENO:
				return end_lineno != END_LINENO_EDEFAULT;
			case PythonastPackage.AST__END_COL_OFFSET:
				return end_col_offset != END_COL_OFFSET_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (lineno: ");
		result.append(lineno);
		result.append(", col_offset: ");
		result.append(col_offset);
		result.append(", end_lineno: ");
		result.append(end_lineno);
		result.append(", end_col_offset: ");
		result.append(end_col_offset);
		result.append(')');
		return result.toString();
	}

} //ASTImpl
