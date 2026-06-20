/**
 */
package pythonast.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import pythonast.ExcepthandlerBase;
import pythonast.NamedElement;
import pythonast.PythonastPackage;
import pythonast.Stmt;
import pythonast.TryStar;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Try Star</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.TryStarImpl#getName <em>Name</em>}</li>
 *   <li>{@link pythonast.impl.TryStarImpl#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.impl.TryStarImpl#getHandlers <em>Handlers</em>}</li>
 *   <li>{@link pythonast.impl.TryStarImpl#getOrelse <em>Orelse</em>}</li>
 *   <li>{@link pythonast.impl.TryStarImpl#getFinalbody <em>Finalbody</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TryStarImpl extends StmtImpl implements TryStar {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The cached value of the '{@link #getBody() <em>Body</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBody()
	 * @generated
	 * @ordered
	 */
	protected EList<Stmt> body;

	/**
	 * The cached value of the '{@link #getHandlers() <em>Handlers</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHandlers()
	 * @generated
	 * @ordered
	 */
	protected EList<ExcepthandlerBase> handlers;

	/**
	 * The cached value of the '{@link #getOrelse() <em>Orelse</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrelse()
	 * @generated
	 * @ordered
	 */
	protected EList<Stmt> orelse;

	/**
	 * The cached value of the '{@link #getFinalbody() <em>Finalbody</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFinalbody()
	 * @generated
	 * @ordered
	 */
	protected EList<Stmt> finalbody;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TryStarImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getTryStar();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.TRY_STAR__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Stmt> getBody() {
		if (body == null) {
			body = new EObjectContainmentEList<Stmt>(Stmt.class, this, PythonastPackage.TRY_STAR__BODY);
		}
		return body;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ExcepthandlerBase> getHandlers() {
		if (handlers == null) {
			handlers = new EObjectContainmentEList<ExcepthandlerBase>(ExcepthandlerBase.class, this, PythonastPackage.TRY_STAR__HANDLERS);
		}
		return handlers;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Stmt> getOrelse() {
		if (orelse == null) {
			orelse = new EObjectContainmentEList<Stmt>(Stmt.class, this, PythonastPackage.TRY_STAR__ORELSE);
		}
		return orelse;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Stmt> getFinalbody() {
		if (finalbody == null) {
			finalbody = new EObjectContainmentEList<Stmt>(Stmt.class, this, PythonastPackage.TRY_STAR__FINALBODY);
		}
		return finalbody;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PythonastPackage.TRY_STAR__BODY:
				return ((InternalEList<?>)getBody()).basicRemove(otherEnd, msgs);
			case PythonastPackage.TRY_STAR__HANDLERS:
				return ((InternalEList<?>)getHandlers()).basicRemove(otherEnd, msgs);
			case PythonastPackage.TRY_STAR__ORELSE:
				return ((InternalEList<?>)getOrelse()).basicRemove(otherEnd, msgs);
			case PythonastPackage.TRY_STAR__FINALBODY:
				return ((InternalEList<?>)getFinalbody()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case PythonastPackage.TRY_STAR__NAME:
				return getName();
			case PythonastPackage.TRY_STAR__BODY:
				return getBody();
			case PythonastPackage.TRY_STAR__HANDLERS:
				return getHandlers();
			case PythonastPackage.TRY_STAR__ORELSE:
				return getOrelse();
			case PythonastPackage.TRY_STAR__FINALBODY:
				return getFinalbody();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case PythonastPackage.TRY_STAR__NAME:
				setName((String)newValue);
				return;
			case PythonastPackage.TRY_STAR__BODY:
				getBody().clear();
				getBody().addAll((Collection<? extends Stmt>)newValue);
				return;
			case PythonastPackage.TRY_STAR__HANDLERS:
				getHandlers().clear();
				getHandlers().addAll((Collection<? extends ExcepthandlerBase>)newValue);
				return;
			case PythonastPackage.TRY_STAR__ORELSE:
				getOrelse().clear();
				getOrelse().addAll((Collection<? extends Stmt>)newValue);
				return;
			case PythonastPackage.TRY_STAR__FINALBODY:
				getFinalbody().clear();
				getFinalbody().addAll((Collection<? extends Stmt>)newValue);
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
			case PythonastPackage.TRY_STAR__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PythonastPackage.TRY_STAR__BODY:
				getBody().clear();
				return;
			case PythonastPackage.TRY_STAR__HANDLERS:
				getHandlers().clear();
				return;
			case PythonastPackage.TRY_STAR__ORELSE:
				getOrelse().clear();
				return;
			case PythonastPackage.TRY_STAR__FINALBODY:
				getFinalbody().clear();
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
			case PythonastPackage.TRY_STAR__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PythonastPackage.TRY_STAR__BODY:
				return body != null && !body.isEmpty();
			case PythonastPackage.TRY_STAR__HANDLERS:
				return handlers != null && !handlers.isEmpty();
			case PythonastPackage.TRY_STAR__ORELSE:
				return orelse != null && !orelse.isEmpty();
			case PythonastPackage.TRY_STAR__FINALBODY:
				return finalbody != null && !finalbody.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == NamedElement.class) {
			switch (derivedFeatureID) {
				case PythonastPackage.TRY_STAR__NAME: return PythonastPackage.NAMED_ELEMENT__NAME;
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == NamedElement.class) {
			switch (baseFeatureID) {
				case PythonastPackage.NAMED_ELEMENT__NAME: return PythonastPackage.TRY_STAR__NAME;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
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
		result.append(" (name: ");
		result.append(name);
		result.append(')');
		return result.toString();
	}

} //TryStarImpl
