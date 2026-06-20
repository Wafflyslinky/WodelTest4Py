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

import pythonast.ClassDef;
import pythonast.ExpressionBase;
import pythonast.Keyword;
import pythonast.NamedElement;
import pythonast.PythonastPackage;
import pythonast.Stmt;
import pythonast.TypeParamBase;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Class Def</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.ClassDefImpl#getName <em>Name</em>}</li>
 *   <li>{@link pythonast.impl.ClassDefImpl#getBases <em>Bases</em>}</li>
 *   <li>{@link pythonast.impl.ClassDefImpl#getKeywords <em>Keywords</em>}</li>
 *   <li>{@link pythonast.impl.ClassDefImpl#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.impl.ClassDefImpl#getDecorator_list <em>Decorator list</em>}</li>
 *   <li>{@link pythonast.impl.ClassDefImpl#getType_params <em>Type params</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ClassDefImpl extends StmtImpl implements ClassDef {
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
	 * The cached value of the '{@link #getBases() <em>Bases</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBases()
	 * @generated
	 * @ordered
	 */
	protected EList<ExpressionBase> bases;

	/**
	 * The cached value of the '{@link #getKeywords() <em>Keywords</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKeywords()
	 * @generated
	 * @ordered
	 */
	protected EList<Keyword> keywords;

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
	 * The cached value of the '{@link #getDecorator_list() <em>Decorator list</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDecorator_list()
	 * @generated
	 * @ordered
	 */
	protected EList<ExpressionBase> decorator_list;

	/**
	 * The cached value of the '{@link #getType_params() <em>Type params</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType_params()
	 * @generated
	 * @ordered
	 */
	protected EList<TypeParamBase> type_params;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ClassDefImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getClassDef();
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
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.CLASS_DEF__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ExpressionBase> getBases() {
		if (bases == null) {
			bases = new EObjectContainmentEList<ExpressionBase>(ExpressionBase.class, this, PythonastPackage.CLASS_DEF__BASES);
		}
		return bases;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Keyword> getKeywords() {
		if (keywords == null) {
			keywords = new EObjectContainmentEList<Keyword>(Keyword.class, this, PythonastPackage.CLASS_DEF__KEYWORDS);
		}
		return keywords;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Stmt> getBody() {
		if (body == null) {
			body = new EObjectContainmentEList<Stmt>(Stmt.class, this, PythonastPackage.CLASS_DEF__BODY);
		}
		return body;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ExpressionBase> getDecorator_list() {
		if (decorator_list == null) {
			decorator_list = new EObjectContainmentEList<ExpressionBase>(ExpressionBase.class, this, PythonastPackage.CLASS_DEF__DECORATOR_LIST);
		}
		return decorator_list;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<TypeParamBase> getType_params() {
		if (type_params == null) {
			type_params = new EObjectContainmentEList<TypeParamBase>(TypeParamBase.class, this, PythonastPackage.CLASS_DEF__TYPE_PARAMS);
		}
		return type_params;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PythonastPackage.CLASS_DEF__BASES:
				return ((InternalEList<?>)getBases()).basicRemove(otherEnd, msgs);
			case PythonastPackage.CLASS_DEF__KEYWORDS:
				return ((InternalEList<?>)getKeywords()).basicRemove(otherEnd, msgs);
			case PythonastPackage.CLASS_DEF__BODY:
				return ((InternalEList<?>)getBody()).basicRemove(otherEnd, msgs);
			case PythonastPackage.CLASS_DEF__DECORATOR_LIST:
				return ((InternalEList<?>)getDecorator_list()).basicRemove(otherEnd, msgs);
			case PythonastPackage.CLASS_DEF__TYPE_PARAMS:
				return ((InternalEList<?>)getType_params()).basicRemove(otherEnd, msgs);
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
			case PythonastPackage.CLASS_DEF__NAME:
				return getName();
			case PythonastPackage.CLASS_DEF__BASES:
				return getBases();
			case PythonastPackage.CLASS_DEF__KEYWORDS:
				return getKeywords();
			case PythonastPackage.CLASS_DEF__BODY:
				return getBody();
			case PythonastPackage.CLASS_DEF__DECORATOR_LIST:
				return getDecorator_list();
			case PythonastPackage.CLASS_DEF__TYPE_PARAMS:
				return getType_params();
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
			case PythonastPackage.CLASS_DEF__NAME:
				setName((String)newValue);
				return;
			case PythonastPackage.CLASS_DEF__BASES:
				getBases().clear();
				getBases().addAll((Collection<? extends ExpressionBase>)newValue);
				return;
			case PythonastPackage.CLASS_DEF__KEYWORDS:
				getKeywords().clear();
				getKeywords().addAll((Collection<? extends Keyword>)newValue);
				return;
			case PythonastPackage.CLASS_DEF__BODY:
				getBody().clear();
				getBody().addAll((Collection<? extends Stmt>)newValue);
				return;
			case PythonastPackage.CLASS_DEF__DECORATOR_LIST:
				getDecorator_list().clear();
				getDecorator_list().addAll((Collection<? extends ExpressionBase>)newValue);
				return;
			case PythonastPackage.CLASS_DEF__TYPE_PARAMS:
				getType_params().clear();
				getType_params().addAll((Collection<? extends TypeParamBase>)newValue);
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
			case PythonastPackage.CLASS_DEF__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PythonastPackage.CLASS_DEF__BASES:
				getBases().clear();
				return;
			case PythonastPackage.CLASS_DEF__KEYWORDS:
				getKeywords().clear();
				return;
			case PythonastPackage.CLASS_DEF__BODY:
				getBody().clear();
				return;
			case PythonastPackage.CLASS_DEF__DECORATOR_LIST:
				getDecorator_list().clear();
				return;
			case PythonastPackage.CLASS_DEF__TYPE_PARAMS:
				getType_params().clear();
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
			case PythonastPackage.CLASS_DEF__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PythonastPackage.CLASS_DEF__BASES:
				return bases != null && !bases.isEmpty();
			case PythonastPackage.CLASS_DEF__KEYWORDS:
				return keywords != null && !keywords.isEmpty();
			case PythonastPackage.CLASS_DEF__BODY:
				return body != null && !body.isEmpty();
			case PythonastPackage.CLASS_DEF__DECORATOR_LIST:
				return decorator_list != null && !decorator_list.isEmpty();
			case PythonastPackage.CLASS_DEF__TYPE_PARAMS:
				return type_params != null && !type_params.isEmpty();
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
				case PythonastPackage.CLASS_DEF__NAME: return PythonastPackage.NAMED_ELEMENT__NAME;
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
				case PythonastPackage.NAMED_ELEMENT__NAME: return PythonastPackage.CLASS_DEF__NAME;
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

} //ClassDefImpl
