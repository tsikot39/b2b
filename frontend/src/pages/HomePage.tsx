import {
  ArrowRight,
  CheckCircle,
  Users,
  TrendingUp,
  Globe,
} from "lucide-react";
import { Link } from "react-router-dom";

export default function HomePage() {
  const stats = [
    { number: "500K+", label: "Active Users", icon: Users },
    { number: "50K+", label: "Verified Suppliers", icon: CheckCircle },
    { number: "$2.5B+", label: "Transaction Volume", icon: TrendingUp },
    { number: "99.9%", label: "Uptime SLA", icon: Globe },
  ];

  const features = [
    {
      title: "Smart Procurement",
      description:
        "AI-powered supplier matching and automated quote requests streamline your procurement process.",
      icon: "🎯",
    },
    {
      title: "Global Network",
      description:
        "Access verified suppliers worldwide with comprehensive background checks and quality assurance.",
      icon: "🌐",
    },
    {
      title: "Secure Transactions",
      description:
        "Enterprise-grade security with escrow services and fraud protection for peace of mind.",
      icon: "🔒",
    },
    {
      title: "Analytics Dashboard",
      description:
        "Real-time insights into your procurement patterns, cost savings, and supplier performance.",
      icon: "📊",
    },
    {
      title: "Bulk Ordering",
      description:
        "Streamlined bulk purchasing with volume discounts and automated reorder management.",
      icon: "📦",
    },
    {
      title: "24/7 Support",
      description:
        "Dedicated account management and round-the-clock technical support for enterprise clients.",
      icon: "🎧",
    },
  ];

  const technologies = [
    { name: "React 18", category: "Frontend" },
    { name: "Spring Boot 3", category: "Backend" },
    { name: "PostgreSQL", category: "Database" },
    { name: "Redis", category: "Caching" },
    { name: "Elasticsearch", category: "Search" },
    { name: "Kubernetes", category: "DevOps" },
  ];

  const testimonials = [
    {
      quote:
        "MarketHub Pro has revolutionized our procurement process, saving us 40% on sourcing costs.",
      author: "Sarah Chen",
      title: "Procurement Director, TechCorp",
    },
    {
      quote:
        "The supplier verification process gives us confidence in every transaction we make.",
      author: "Michael Rodriguez",
      title: "Supply Chain Manager, GlobalMfg",
    },
  ];

  const benefits = [
    "Reduce procurement costs by up to 40%",
    "Access to 50,000+ verified suppliers globally",
    "Streamlined quote-to-order process",
    "Real-time inventory and pricing updates",
    "Automated compliance and audit trails",
  ];

  return (
    <>
      {/* Hero Section */}
      <section
        className="relative overflow-hidden bg-gradient-to-br from-slate-50 via-blue-50 to-indigo-50 px-4 sm:px-6 lg:px-8 flex items-center justify-center"
        style={{ minHeight: "calc(100vh - 64px)" }}
      >
        <div className="max-w-7xl mx-auto w-full">
          <div className="text-center">
            <h1 className="text-5xl md:text-7xl font-bold text-slate-800 mb-6 leading-tight">
              Enterprise B2B
              <span className="block bg-gradient-to-r from-blue-600 to-purple-600 bg-clip-text text-transparent">
                Marketplace Platform
              </span>
            </h1>
            <p className="text-xl text-slate-600 mb-8 max-w-3xl mx-auto leading-relaxed">
              Connect with verified suppliers, streamline procurement processes,
              and scale your business with our enterprise-grade B2B marketplace
              solution.
            </p>
            <div className="flex flex-col sm:flex-row gap-4 justify-center items-center mb-16">
              <Link
                to="/register"
                className="group bg-gradient-to-r from-blue-600 to-purple-600 text-white px-8 py-4 rounded-lg font-semibold hover:from-blue-700 hover:to-purple-700 transition-all duration-300 transform hover:scale-105 shadow-lg hover:shadow-xl flex items-center"
              >
                Explore Marketplace
                <ArrowRight className="ml-2 h-5 w-5 group-hover:translate-x-1 transition-transform" />
              </Link>
              <Link
                to="/products"
                className="border-2 border-slate-300 text-slate-700 px-8 py-4 rounded-lg font-semibent hover:border-blue-500 hover:text-blue-600 transition-all duration-300 flex items-center"
              >
                Watch Demo
                <span className="ml-2 w-8 h-8 bg-slate-100 rounded-full flex items-center justify-center">
                  ▶
                </span>
              </Link>
            </div>

            {/* Hero Stats - Integrated into hero section */}
            <div className="grid grid-cols-2 md:grid-cols-4 gap-8 max-w-4xl mx-auto">
              {stats.map((stat) => (
                <div
                  key={stat.label}
                  className="text-center group hover:-translate-y-2 transition-transform duration-300"
                >
                  <div className="inline-flex items-center justify-center w-12 h-12 bg-white/20 backdrop-blur-sm rounded-lg mb-4 group-hover:bg-white/30 group-hover:shadow-lg transition-all">
                    <stat.icon className="w-6 h-6 text-blue-600" />
                  </div>
                  <div className="text-3xl font-bold text-slate-800 mb-2">
                    {stat.number}
                  </div>
                  <div className="text-slate-600 text-sm font-medium">
                    {stat.label}
                  </div>
                </div>
              ))}
            </div>
          </div>
        </div>
      </section>

      {/* Features Grid */}
      <section className="py-20 bg-gradient-to-b from-white/60 to-slate-50/60">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-16">
            <h2 className="text-4xl font-bold text-slate-800 mb-4">
              Powerful Features for Modern B2B
            </h2>
            <p className="text-xl text-slate-600 max-w-2xl mx-auto">
              Everything you need to streamline procurement, connect with
              suppliers, and grow your business efficiently.
            </p>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">
            {features.map((feature) => (
              <div
                key={feature.title}
                className="group hover:-translate-y-2 transition-all duration-300"
              >
                <div className="bg-white/80 backdrop-blur-sm p-8 rounded-2xl border border-slate-200/60 hover:shadow-xl hover:border-blue-200 transition-all duration-300">
                  <div className="text-4xl mb-4">{feature.icon}</div>
                  <h3 className="text-xl font-semibold text-slate-800 mb-3">
                    {feature.title}
                  </h3>
                  <p className="text-slate-600 leading-relaxed">
                    {feature.description}
                  </p>
                </div>
              </div>
            ))}
          </div>
        </div>
      </section>

      {/* Technology Stack */}
      <section className="py-16 bg-slate-900 text-white">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-12">
            <h2 className="text-3xl font-bold mb-4">
              Built with Modern Technology
            </h2>
            <p className="text-slate-400 max-w-2xl mx-auto">
              Powered by industry-leading technologies for scalability,
              security, and performance.
            </p>
          </div>

          <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-6 gap-6">
            {technologies.map((tech) => (
              <div key={tech.name} className="text-center group">
                <div className="bg-slate-800 p-6 rounded-xl hover:bg-slate-700 transition-colors duration-200">
                  <div className="text-lg font-semibold mb-2">{tech.name}</div>
                  <div className="text-sm text-slate-400">{tech.category}</div>
                </div>
              </div>
            ))}
          </div>
        </div>
      </section>

      {/* Benefits Section */}
      <section className="py-20 bg-gradient-to-r from-blue-50 to-purple-50">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 lg:grid-cols-2 gap-16 items-center">
            <div>
              <h2 className="text-4xl font-bold text-slate-800 mb-6">
                Transform Your Procurement Process
              </h2>
              <p className="text-lg text-slate-600 mb-8">
                Join thousands of businesses that have revolutionized their
                supply chain management with MarketHub Pro.
              </p>

              <div className="space-y-4">
                {benefits.map((benefit) => (
                  <div key={benefit} className="flex items-start space-x-3">
                    <CheckCircle className="w-6 h-6 text-green-500 mt-0.5 flex-shrink-0" />
                    <span className="text-slate-700">{benefit}</span>
                  </div>
                ))}
              </div>
            </div>

            <div className="space-y-6">
              {testimonials.map((testimonial) => (
                <div
                  key={testimonial.author}
                  className="bg-white/80 backdrop-blur-sm p-6 rounded-xl border border-slate-200/60 shadow-sm"
                >
                  <p className="text-slate-700 mb-4 italic">
                    "{testimonial.quote}"
                  </p>
                  <div>
                    <div className="font-semibold text-slate-800">
                      {testimonial.author}
                    </div>
                    <div className="text-sm text-slate-500">
                      {testimonial.title}
                    </div>
                  </div>
                </div>
              ))}
            </div>
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className="py-20 bg-gradient-to-r from-blue-600 to-purple-600 text-white">
        <div className="max-w-4xl mx-auto text-center px-4 sm:px-6 lg:px-8">
          <h2 className="text-4xl md:text-5xl font-bold mb-6">
            Ready to Transform Your Business?
          </h2>
          <p className="text-xl text-blue-100 mb-8">
            Join the leading B2B marketplace and connect with verified suppliers
            worldwide.
          </p>
          <div className="flex flex-col sm:flex-row gap-4 justify-center">
            <Link
              to="/register"
              className="bg-white text-blue-600 px-8 py-4 rounded-lg font-semibold hover:bg-slate-50 transition-colors duration-200 shadow-lg"
            >
              Start Free Trial
            </Link>
            <Link
              to="/products"
              className="border-2 border-white text-white px-8 py-4 rounded-lg font-semibold hover:bg-white hover:text-blue-600 transition-all duration-200"
            >
              Schedule Demo
            </Link>
          </div>
        </div>
      </section>
    </>
  );
}
