"use client";
import { usePathname } from "next/navigation";
import { menuList, sidebarMenus } from "@/app/guide/constants/navigation";
import Link from "next/link";

const GuideNav = () => {
  const pathname = usePathname();

  return (
    <aside className="guideNav">
      <div className="guideLogo">
        <Link href="/guide">ITDO Design System</Link>
      </div>

      {menuList.map((menu) => (
        <div className="guideMenu" key={menu.section}>
          <p className="guideMenuTitle">{menu.label}</p>
          <ul className="guideMenuList">
            {sidebarMenus[menu.section].map((item) => (
              <li key={item.path} className={pathname === item.path ? "active" : ""}>
                <Link href={item.path}>{item.label}</Link>
              </li>
            ))}
          </ul>
        </div>
      ))}
    </aside>
  )
}
export default GuideNav
