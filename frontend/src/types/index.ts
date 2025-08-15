// User related types
export interface User {
  id: number;
  email: string;
  firstName: string;
  lastName: string;
  phone?: string;
  status: UserStatus;
  emailVerified: boolean;
  lastLoginAt?: string;
  roles: Role[];
  company?: Company;
  createdAt: string;
  updatedAt: string;
  version: number;
}

export interface Role {
  id: number;
  name: string;
  description?: string;
  permissions: Permission[];
  createdAt: string;
  updatedAt: string;
}

export interface Permission {
  id: number;
  name: string;
  description?: string;
  resource: string;
  action: string;
  createdAt: string;
  updatedAt: string;
}

export enum UserStatus {
  PENDING = "PENDING",
  ACTIVE = "ACTIVE",
  INACTIVE = "INACTIVE",
  SUSPENDED = "SUSPENDED",
  EXPIRED = "EXPIRED",
  PASSWORD_EXPIRED = "PASSWORD_EXPIRED",
}

// Authentication related types
export interface LoginCredentials {
  email: string;
  password: string;
  rememberMe?: boolean;
}

export interface RegisterData {
  email: string;
  password: string;
  confirmPassword: string;
  firstName: string;
  lastName: string;
  phone?: string;
  companyName?: string;
  companyType?: CompanyType;
  acceptTerms: boolean;
}

export interface AuthResponse {
  user: User;
  token: string;
  refreshToken?: string;
  expiresIn: number;
}

// Company related types
export interface Company {
  id: number;
  name: string;
  registrationNumber: string;
  taxId: string;
  type: CompanyType;
  description?: string;
  website?: string;
  industry?: string;
  email: string;
  phone?: string;
  fax?: string;
  address: string;
  city: string;
  state: string;
  postalCode: string;
  country: string;
  employeeCount?: number;
  annualRevenue?: number;
  establishedYear?: number;
  status: CompanyStatus;
  verificationStatus: VerificationStatus;
  verifiedAt?: string;
  verifiedBy?: User;
  logoUrl?: string;
  documentUrls: string[];
  isVendor: boolean;
  vendorApprovedAt?: string;
  vendorApprovedBy?: User;
  commissionRate?: number;
  users: User[];
  products: Product[];
  createdAt: string;
  updatedAt: string;
  version: number;
}

export enum CompanyType {
  CORPORATION = "CORPORATION",
  LLC = "LLC",
  PARTNERSHIP = "PARTNERSHIP",
  SOLE_PROPRIETORSHIP = "SOLE_PROPRIETORSHIP",
  NON_PROFIT = "NON_PROFIT",
  GOVERNMENT = "GOVERNMENT",
  OTHER = "OTHER",
}

export enum CompanyStatus {
  PENDING = "PENDING",
  ACTIVE = "ACTIVE",
  INACTIVE = "INACTIVE",
  SUSPENDED = "SUSPENDED",
  DELETED = "DELETED",
}

export enum VerificationStatus {
  UNVERIFIED = "UNVERIFIED",
  PENDING = "PENDING",
  VERIFIED = "VERIFIED",
  REJECTED = "REJECTED",
}

// Product related types
export interface Product {
  id: number;
  name: string;
  sku: string;
  description?: string;
  shortDescription?: string;
  price: number;
  wholesalePrice?: number;
  costPrice?: number;
  compareAtPrice?: number;
  status: ProductStatus;
  approvalStatus: ApprovalStatus;
  approvedAt?: string;
  approvedBy?: User;
  trackInventory: boolean;
  stockQuantity: number;
  reservedQuantity: number;
  lowStockThreshold?: number;
  allowBackorder: boolean;
  weight?: number;
  weightUnit?: string;
  length?: number;
  width?: number;
  height?: number;
  dimensionUnit?: string;
  metaTitle?: string;
  metaDescription?: string;
  searchKeywords?: string;
  hasTierPricing: boolean;
  pricingTiers: ProductTier[];
  images: ProductImage[];
  variations: ProductVariation[];
  vendor: Company;
  category: Category;
  brand?: Brand;
  createdAt: string;
  updatedAt: string;
  createdBy?: User;
  updatedBy?: User;
  version: number;
}

export interface ProductTier {
  id: number;
  minQuantity: number;
  price: number;
  discountPercentage?: number;
  product: Product;
}

export interface ProductImage {
  id: number;
  imageUrl: string;
  altText?: string;
  isPrimary: boolean;
  sortOrder: number;
  fileSize?: number;
  fileType?: string;
  width?: number;
  height?: number;
  product: Product;
}

export interface ProductVariation {
  id: number;
  sku: string;
  name: string;
  price?: number;
  stockQuantity: number;
  reservedQuantity: number;
  weight?: number;
  imageUrl?: string;
  isActive: boolean;
  product: Product;
  attributes: ProductVariationAttribute[];
}

export interface ProductVariationAttribute {
  id: number;
  attributeName: string;
  attributeValue: string;
  variation: ProductVariation;
}

export enum ProductStatus {
  DRAFT = "DRAFT",
  ACTIVE = "ACTIVE",
  INACTIVE = "INACTIVE",
  DISCONTINUED = "DISCONTINUED",
  OUT_OF_STOCK = "OUT_OF_STOCK",
}

export enum ApprovalStatus {
  PENDING = "PENDING",
  APPROVED = "APPROVED",
  REJECTED = "REJECTED",
  NEEDS_REVIEW = "NEEDS_REVIEW",
}

// Category and Brand types
export interface Category {
  id: number;
  name: string;
  slug: string;
  description?: string;
  imageUrl?: string;
  iconUrl?: string;
  isActive: boolean;
  sortOrder: number;
  metaTitle?: string;
  metaDescription?: string;
  metaKeywords?: string;
  parent?: Category;
  children: Category[];
  products: Product[];
  createdAt: string;
  updatedAt: string;
  version: number;
}

export interface Brand {
  id: number;
  name: string;
  slug: string;
  description?: string;
  logoUrl?: string;
  website?: string;
  isActive: boolean;
  metaTitle?: string;
  metaDescription?: string;
  products: Product[];
  createdAt: string;
  updatedAt: string;
  version: number;
}

// Order related types
export interface Order {
  id: number;
  orderNumber: string;
  status: OrderStatus;
  type: OrderType;
  customer: User;
  customerCompany: Company;
  subtotal: number;
  taxAmount: number;
  shippingAmount: number;
  discountAmount: number;
  totalAmount: number;
  billingAddress: string;
  billingCity: string;
  billingState: string;
  billingPostalCode: string;
  billingCountry: string;
  shippingAddress?: string;
  shippingCity?: string;
  shippingState?: string;
  shippingPostalCode?: string;
  shippingCountry?: string;
  shippingMethod?: string;
  trackingNumber?: string;
  orderDate: string;
  requiredDate?: string;
  shippedDate?: string;
  deliveredDate?: string;
  cancelledDate?: string;
  specialInstructions?: string;
  internalNotes?: string;
  paymentMethod?: string;
  paymentStatus: PaymentStatus;
  paymentReference?: string;
  orderItems: OrderItem[];
  statusHistory: OrderStatusHistory[];
  createdAt: string;
  updatedAt: string;
  version: number;
}

export interface OrderItem {
  id: number;
  quantity: number;
  unitPrice: number;
  totalPrice: number;
  discountAmount: number;
  discountPercentage: number;
  productName: string;
  productSku: string;
  productDescription?: string;
  productImageUrl?: string;
  vendorName: string;
  vendorCommissionRate?: number;
  commissionAmount?: number;
  variationName?: string;
  variationAttributes?: string;
  fulfillmentStatus: FulfillmentStatus;
  shippedQuantity: number;
  deliveredQuantity: number;
  returnedQuantity: number;
  order: Order;
  product: Product;
  productVariation?: ProductVariation;
  createdAt: string;
  updatedAt: string;
}

export interface OrderStatusHistory {
  id: number;
  fromStatus?: OrderStatus;
  toStatus: OrderStatus;
  notes?: string;
  updatedAt: string;
  order: Order;
  updatedBy?: User;
}

export enum OrderStatus {
  PENDING = "PENDING",
  CONFIRMED = "CONFIRMED",
  PROCESSING = "PROCESSING",
  SHIPPED = "SHIPPED",
  DELIVERED = "DELIVERED",
  COMPLETED = "COMPLETED",
  CANCELLED = "CANCELLED",
  REFUNDED = "REFUNDED",
}

export enum OrderType {
  PURCHASE = "PURCHASE",
  QUOTE = "QUOTE",
  RETURN = "RETURN",
}

export enum PaymentStatus {
  PENDING = "PENDING",
  PAID = "PAID",
  PARTIALLY_PAID = "PARTIALLY_PAID",
  REFUNDED = "REFUNDED",
  FAILED = "FAILED",
}

export enum FulfillmentStatus {
  PENDING = "PENDING",
  PROCESSING = "PROCESSING",
  PARTIALLY_SHIPPED = "PARTIALLY_SHIPPED",
  SHIPPED = "SHIPPED",
  DELIVERED = "DELIVERED",
  CANCELLED = "CANCELLED",
  RETURNED = "RETURNED",
}

// Shopping Cart types
export interface CartItem {
  id: string;
  product: Product;
  variation?: ProductVariation;
  quantity: number;
  unitPrice: number;
  totalPrice: number;
  addedAt: string;
}

export interface Cart {
  items: CartItem[];
  subtotal: number;
  totalItems: number;
  totalQuantity: number;
}

// Search and Filter types
export interface SearchFilters {
  query?: string;
  categoryId?: number;
  brandId?: number;
  vendorId?: number;
  minPrice?: number;
  maxPrice?: number;
  inStock?: boolean;
  status?: ProductStatus[];
  sortBy?: string;
  sortDirection?: "asc" | "desc";
  page?: number;
  size?: number;
}

export interface SearchResult<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  currentPage: number;
  size: number;
  first: boolean;
  last: boolean;
  empty: boolean;
}

// API Response types
export interface ApiResponse<T> {
  success: boolean;
  data: T;
  message?: string;
  errors?: string[];
  timestamp: string;
}

export interface PaginatedResponse<T> {
  content: T[];
  pageable: {
    sort: {
      sorted: boolean;
      unsorted: boolean;
      empty: boolean;
    };
    pageNumber: number;
    pageSize: number;
    offset: number;
    paged: boolean;
    unpaged: boolean;
  };
  totalElements: number;
  totalPages: number;
  last: boolean;
  first: boolean;
  numberOfElements: number;
  size: number;
  number: number;
  sort: {
    sorted: boolean;
    unsorted: boolean;
    empty: boolean;
  };
  empty: boolean;
}

// Form types
export interface LoginForm {
  email: string;
  password: string;
  rememberMe?: boolean;
}

export interface RegisterForm {
  email: string;
  password: string;
  confirmPassword: string;
  firstName: string;
  lastName: string;
  phone?: string;
  companyName: string;
  companyType: CompanyType;
  acceptTerms: boolean;
}

export interface ForgotPasswordForm {
  email: string;
}

export interface ResetPasswordForm {
  token: string;
  newPassword: string;
  confirmPassword: string;
}

export interface ChangePasswordForm {
  currentPassword: string;
  newPassword: string;
  confirmPassword: string;
}

export interface ProfileForm {
  firstName: string;
  lastName: string;
  phone?: string;
  email: string;
}

export interface CompanyProfileForm {
  name: string;
  description?: string;
  website?: string;
  industry?: string;
  phone?: string;
  fax?: string;
  address: string;
  city: string;
  state: string;
  postalCode: string;
  country: string;
  employeeCount?: number;
  annualRevenue?: number;
  establishedYear?: number;
}

// Utility types
export type Nullable<T> = T | null;
export type Optional<T> = T | undefined;
export type ID = string | number;

// Component props types
export interface BaseProps {
  className?: string;
  children?: React.ReactNode;
}

export interface LoadingProps extends BaseProps {
  loading?: boolean;
  size?: "sm" | "md" | "lg";
}

export interface ErrorProps extends BaseProps {
  error?: string | Error | null;
  retry?: () => void;
}

// Theme types
export type Theme = "light" | "dark" | "system";

// Navigation types
export interface NavItem {
  label: string;
  href: string;
  icon?: React.ComponentType<{ className?: string }>;
  badge?: string | number;
  children?: NavItem[];
}

// Authentication types
export interface AuthState {
  user: User | null;
  isAuthenticated: boolean;
  isLoading: boolean;
  permissions: string[];
}

export interface LoginCredentials {
  email: string;
  password: string;
  rememberMe?: boolean;
}

// File upload types
export interface FileUploadResponse {
  url: string;
  filename: string;
  size: number;
  contentType: string;
}

export interface UploadProgress {
  loaded: number;
  total: number;
  percentage: number;
}
