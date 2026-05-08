import React, { useState, useEffect } from "react";
import { Github, Smartphone, ShieldCheck, History, Settings, ExternalLink, Moon, Sun, BellRing, PhoneMissed } from "lucide-react";
import { motion, AnimatePresence } from "motion/react";

export default function App() {
  const [isGitHubConnected, setIsGitHubConnected] = useState(false);
  const [githubUser, setGithubUser] = useState<any>(null);
  const [activeTab, setActiveTab] = useState("overview");

  // OAuth Success Listener
  useEffect(() => {
    const handleMessage = (event: MessageEvent) => {
      if (event.data?.type === "OAUTH_AUTH_SUCCESS") {
        setIsGitHubConnected(true);
        // In a real app, you would fetch user data from GitHub here
        setGithubUser({ login: "Connected User", avatar_url: "https://github.com/identicons/user.png" });
      }
    };
    window.addEventListener("message", handleMessage);
    return () => window.removeEventListener("message", handleMessage);
  }, []);

  const handleConnectGitHub = async () => {
    try {
      const response = await fetch("/api/auth/github/url");
      const { url } = await response.json();
      window.open(url, "github_oauth", "width=600,height=700");
    } catch (error) {
      console.error("Failed to start GitHub OAuth:", error);
    }
  };

  return (
    <div className="min-h-screen bg-[#F8FAFC] text-[#1E293B] font-sans selection:bg-blue-100">
      {/* Sidebar */}
      <div className="fixed left-0 top-0 h-full w-64 bg-white border-r border-slate-200 p-6 z-20 hidden md:block">
        <div className="flex items-center gap-3 mb-10 px-2">
          <div className="bg-blue-600 p-2 rounded-xl text-white">
            <PhoneMissed size={24} />
          </div>
          <span className="font-bold text-xl tracking-tight">AutoReply</span>
        </div>

        <nav className="space-y-1">
          {[
            { id: "overview", label: "Overview", icon: Smartphone },
            { id: "history", label: "History", icon: History },
            { id: "settings", label: "Settings", icon: Settings },
            { id: "github", label: "GitHub Sync", icon: Github },
          ].map((item) => (
            <button
              key={item.id}
              onClick={() => setActiveTab(item.id)}
              className={`w-full flex items-center gap-3 px-4 py-3 rounded-xl transition-all duration-200 ${
                activeTab === item.id 
                  ? "bg-blue-50 text-blue-600 font-semibold" 
                  : "text-slate-500 hover:bg-slate-50 hover:text-slate-900"
              }`}
            >
              <item.icon size={20} />
              {item.label}
            </button>
          ))}
        </nav>

        <div className="absolute bottom-10 left-6 right-6">
          <div className="p-4 bg-slate-50 rounded-2xl border border-slate-100">
            <p className="text-xs font-medium text-slate-400 uppercase tracking-wider mb-2">Device Status</p>
            <div className="flex items-center gap-2 text-green-500 font-medium text-sm">
              <div className="w-2 h-2 rounded-full bg-green-500 animate-pulse" />
              Connected
            </div>
          </div>
        </div>
      </div>

      {/* Main Content */}
      <main className="md:ml-64 p-4 md:p-10">
        <header className="flex flex-col md:flex-row md:items-center justify-between gap-4 mb-10">
          <div>
            <h1 className="text-3xl font-bold text-slate-900 tracking-tight">
              {activeTab === "overview" && "Dashboard Overview"}
              {activeTab === "history" && "Activity History"}
              {activeTab === "settings" && "App Settings"}
              {activeTab === "github" && "GitHub Integration"}
            </h1>
            <p className="text-slate-500 mt-1">Manage your auto-reply configurations and sync status.</p>
          </div>
          
          <div className="flex items-center gap-3">
            <button className="p-2.5 rounded-full hover:bg-white hover:shadow-sm border border-transparent hover:border-slate-200 transition-all">
              <BellRing size={20} className="text-slate-600" />
            </button>
            <div className="h-10 w-10 rounded-full bg-slate-200 bg-gradient-to-tr from-blue-100 to-indigo-100" />
          </div>
        </header>

        <AnimatePresence mode="wait">
          {activeTab === "github" && (
            <motion.div
              key="github"
              initial={{ opacity: 0, y: 10 }}
              animate={{ opacity: 1, y: 0 }}
              exit={{ opacity: 0, y: -10 }}
              className="max-w-3xl"
            >
              <div className="bg-white rounded-3xl border border-slate-200 shadow-sm overflow-hidden mb-6">
                <div className="p-8 md:p-12 text-center">
                  <div className="inline-flex items-center justify-center w-20 h-20 rounded-full bg-slate-900 text-white mb-6">
                    <Github size={40} />
                  </div>
                  <h2 className="text-2xl font-bold text-slate-900 mb-3">
                    {isGitHubConnected ? "GitHub Account Connected" : "Connect your GitHub Account"}
                  </h2>
                  <p className="text-slate-500 max-w-md mx-auto mb-10 leading-relaxed">
                    Sync your missed call history to private GitHub Gists or back up your custom templates securely in the cloud.
                  </p>

                  {isGitHubConnected ? (
                    <div className="flex flex-col items-center gap-4">
                      <div className="flex items-center gap-3 px-6 py-3 bg-slate-50 rounded-2xl border border-slate-200">
                        <img src={githubUser.avatar_url} className="w-8 h-8 rounded-full" alt="" />
                        <span className="font-semibold text-slate-900">{githubUser.login}</span>
                        <div className="w-2 h-2 rounded-full bg-green-500" />
                      </div>
                      <button 
                        onClick={() => setIsGitHubConnected(false)}
                        className="text-sm font-semibold text-red-500 hover:text-red-600 transition-colors"
                      >
                        Disconnect Account
                      </button>
                    </div>
                  ) : (
                    <button
                      onClick={handleConnectGitHub}
                      className="group flex items-center gap-3 px-8 py-4 bg-slate-900 text-white font-bold rounded-2xl hover:bg-slate-800 transition-all duration-300 hover:shadow-xl active:scale-95 mx-auto"
                    >
                      <Github size={20} />
                      Connect with GitHub
                      <ExternalLink size={16} className="opacity-50 group-hover:opacity-100 transition-opacity" />
                    </button>
                  )}
                </div>

                <div className="bg-slate-50 border-t border-slate-200 p-8">
                  <h3 className="font-bold text-slate-900 mb-4 px-2">How it works</h3>
                  <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                    {[
                      { title: "Cloud Backup", desc: "Your settings and templates are stored as private Gists.", icon: ShieldCheck },
                      { title: "Universal Sync", desc: "Restore your configuration on any Android device.", icon: Smartphone },
                    ].map((feature, i) => (
                      <div key={i} className="flex gap-4 p-4 bg-white rounded-2xl border border-slate-100 shadow-sm">
                        <div className="text-blue-600">
                          <feature.icon size={24} />
                        </div>
                        <div>
                          <p className="font-bold text-slate-900 text-sm leading-none mb-1">{feature.title}</p>
                          <p className="text-slate-500 text-xs leading-relaxed">{feature.desc}</p>
                        </div>
                      </div>
                    ))}
                  </div>
                </div>
              </div>

              <div className="bg-amber-50 border border-amber-200 rounded-2xl p-6 flex gap-4">
                <div className="text-amber-600 shrink-0">
                  <ShieldCheck size={24} />
                </div>
                <div>
                  <p className="font-bold text-amber-900 text-sm">Security Note</p>
                  <p className="text-amber-800 text-sm leading-relaxed mt-1">
                    We only request access to your Public/Private Gists and Basic Profile. We never access your repositories or sensitive code.
                  </p>
                </div>
              </div>
            </motion.div>
          )}

          {activeTab === "overview" && (
            <motion.div
              key="overview"
              initial={{ opacity: 0, y: 10 }}
              animate={{ opacity: 1, y: 0 }}
              exit={{ opacity: 0, y: -10 }}
              className="grid grid-cols-1 md:grid-cols-3 gap-6"
            >
              <div className="md:col-span-2 space-y-6">
                <div className="bg-white p-8 rounded-3xl border border-slate-200 shadow-sm">
                  <div className="flex items-center justify-between mb-8">
                    <h2 className="text-xl font-bold text-slate-900">Live Statistics</h2>
                    <select className="bg-slate-50 border border-slate-200 rounded-lg px-3 py-1.5 text-sm font-medium outline-none text-slate-600">
                      <option>Last 7 Days</option>
                      <option>Last 30 Days</option>
                    </select>
                  </div>
                  
                  <div className="grid grid-cols-2 sm:grid-cols-3 gap-8">
                    {[
                      { label: "Total Replies", value: "128", trend: "+12%" },
                      { label: "Missed Calls", value: "142", trend: "+8%" },
                      { label: "Success Rate", value: "98.2%", trend: "+2.1%" },
                    ].map((stat, i) => (
                      <div key={i}>
                        <p className="text-sm font-medium text-slate-500 mb-2">{stat.label}</p>
                        <p className="text-3xl font-black text-slate-900 tracking-tight">{stat.value}</p>
                        <p className="text-xs font-bold text-green-500 mt-1">{stat.trend} week</p>
                      </div>
                    ))}
                  </div>
                </div>

                <div className="bg-white p-8 rounded-3xl border border-slate-200 shadow-sm">
                  <h2 className="text-xl font-bold text-slate-900 mb-6">Recent Activity</h2>
                  <div className="space-y-4">
                    {[
                      { name: "+1 242 555 0122", time: "2 mins ago", status: "Sent" },
                      { name: "+44 20 7946 0958", time: "1 hour ago", status: "Sent" },
                      { name: "+91 98765 43210", time: "3 hours ago", status: "Pending" },
                    ].map((item, i) => (
                      <div key={i} className="flex items-center justify-between p-4 rounded-2xl hover:bg-slate-50 transition-colors group">
                        <div className="flex items-center gap-4">
                          <div className="w-10 h-10 rounded-full bg-blue-50 flex items-center justify-center text-blue-600 group-hover:bg-blue-600 group-hover:text-white transition-colors">
                            <History size={18} />
                          </div>
                          <div>
                            <p className="font-bold text-slate-900">{item.name}</p>
                            <p className="text-xs text-slate-400 font-medium">{item.time}</p>
                          </div>
                        </div>
                        <span className={`px-3 py-1 rounded-full text-xs font-bold ${
                          item.status === "Sent" ? "bg-green-100 text-green-700" : "bg-amber-100 text-amber-700"
                        }`}>
                          {item.status}
                        </span>
                      </div>
                    ))}
                  </div>
                </div>
              </div>

              <div className="space-y-6">
                <div className="bg-gradient-to-br from-blue-600 to-indigo-700 p-8 rounded-3xl text-white shadow-lg shadow-blue-200">
                  <h3 className="text-xl font-bold mb-2">Premium Feature</h3>
                  <p className="text-blue-100 text-sm mb-6 leading-relaxed">Unlock advanced AI analysis for missed calls and smart reply suggestions.</p>
                  <button className="w-full py-3 bg-white text-blue-600 font-bold rounded-xl hover:bg-blue-50 transition-colors shadow-sm">
                    Upgrade Now
                  </button>
                </div>

                <div className="bg-white p-8 rounded-3xl border border-slate-200 shadow-sm font-semibold">
                  <h3 className="text-slate-900 text-sm tracking-tight mb-4 uppercase opacity-40">System Overview</h3>
                  <div className="space-y-4 text-sm text-slate-700">
                    <div className="flex justify-between">
                      <span>App Version</span>
                      <span className="text-slate-900">v1.2.4 (stable)</span>
                    </div>
                    <div className="flex justify-between">
                      <span>Last Sync</span>
                      <span className="text-slate-900">4m ago</span>
                    </div>
                    <div className="flex justify-between">
                      <span>Local Logs</span>
                      <span className="text-slate-900">14.2 MB</span>
                    </div>
                  </div>
                </div>
              </div>
            </motion.div>
          )}
        </AnimatePresence>
      </main>
    </div>
  );
}
