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

import pythonast.AsyncWith;
import pythonast.NamedElement;
import pythonast.PythonastPackage;
import pythonast.Stmt;
import pythonast.WithItem;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Async With</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.AsyncWithImpl#getName <em>Name</em>}</li>
 *   <li>{@link pythonast.impl.AsyncWithImpl#getItems <em>Items</em>}</li>
 *   <li>{@link pythonast.impl.AsyncWithImpl#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.impl.AsyncWithImpl#getType_comment <em>Type comment</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AsyncWithImpl extends StmtImpl implements AsyncWith {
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
	 * The cached value of the '{@link #getItems() <em>Items</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getItems()
	 * @generated
	 * @ordered
	 */
	protected EList<WithItem> items;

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
	 * The default value of the '{@link #getType_comment() <em>Type comment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType_comment()
	 * @generated
	 * @ordered
	 */
	protected static final String TYPE_COMMENT_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getType_comment() <em>Type comment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType_comment()
	 * @generated
	 * @ordered
	 */
	protected String type_comment = TYPE_COMMENT_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AsyncWithImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getAsyncWith();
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
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_WITH__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<WithItem> getItems() {
		if (items == null) {
			items = new EObjectContainmentEList<WithItem>(WithItem.class, this, PythonastPackage.ASYNC_WITH__ITEMS);
		}
		return items;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Stmt> getBody() {
		if (body == null) {
			body = new EObjectContainmentEList<Stmt>(Stmt.class, this, PythonastPackage.ASYNC_WITH__BODY);
		}
		return body;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getType_comment() {
		return type_comment;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setType_comment(String newType_comment) {
		String oldType_comment = type_comment;
		type_comment = newType_comment;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ASYNC_WITH__TYPE_COMMENT, oldType_comment, type_comment));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PythonastPackage.ASYNC_WITH__ITEMS:
				return ((InternalEList<?>)getItems()).basicRemove(otherEnd, msgs);
			case PythonastPackage.ASYNC_WITH__BODY:
				return ((InternalEList<?>)getBody()).basicRemove(otherEnd, msgs);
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
			case PythonastPackage.ASYNC_WITH__NAME:
				return getName();
			case PythonastPackage.ASYNC_WITH__ITEMS:
				return getItems();
			case PythonastPackage.ASYNC_WITH__BODY:
				return getBody();
			case PythonastPackage.ASYNC_WITH__TYPE_COMMENT:
				return getType_comment();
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
			case PythonastPackage.ASYNC_WITH__NAME:
				setName((String)newValue);
				return;
			case PythonastPackage.ASYNC_WITH__ITEMS:
				getItems().clear();
				getItems().addAll((Collection<? extends WithItem>)newValue);
				return;
			case PythonastPackage.ASYNC_WITH__BODY:
				getBody().clear();
				getBody().addAll((Collection<? extends Stmt>)newValue);
				return;
			case PythonastPackage.ASYNC_WITH__TYPE_COMMENT:
				setType_comment((String)newValue);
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
			case PythonastPackage.ASYNC_WITH__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PythonastPackage.ASYNC_WITH__ITEMS:
				getItems().clear();
				return;
			case PythonastPackage.ASYNC_WITH__BODY:
				getBody().clear();
				return;
			case PythonastPackage.ASYNC_WITH__TYPE_COMMENT:
				setType_comment(TYPE_COMMENT_EDEFAULT);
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
			case PythonastPackage.ASYNC_WITH__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PythonastPackage.ASYNC_WITH__ITEMS:
				return items != null && !items.isEmpty();
			case PythonastPackage.ASYNC_WITH__BODY:
				return body != null && !body.isEmpty();
			case PythonastPackage.ASYNC_WITH__TYPE_COMMENT:
				return TYPE_COMMENT_EDEFAULT == null ? type_comment != null : !TYPE_COMMENT_EDEFAULT.equals(type_comment);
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
				case PythonastPackage.ASYNC_WITH__NAME: return PythonastPackage.NAMED_ELEMENT__NAME;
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
				case PythonastPackage.NAMED_ELEMENT__NAME: return PythonastPackage.ASYNC_WITH__NAME;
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
		result.append(", type_comment: ");
		result.append(type_comment);
		result.append(')');
		return result.toString();
	}

} //AsyncWithImpl
