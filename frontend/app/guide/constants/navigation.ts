export type MenuItem = {
  label: string;
  path: string;
  section: string;
};

export type SidebarMenuItem = {
  label: string;
  path: string;
};

export const menuList: MenuItem[] = [
  {
    label: "오버뷰",
    path: "/guide",
    section: "overview",
  },
  {
    label: "만들 것",
    path: "/guide/plan/page",
    section: "plan",
  },
  {
    label: "디자인 토큰",
    path: "/guide/token/color",
    section: "color",
  },
  {
    label: "컴포넌트",
    path: "/guide/component/button",
    section: "component",
  },
];

export const sidebarMenus: Record<string, SidebarMenuItem[]> = {
  overview: [
    { label: "소개", path: "/guide" },
  ],

  plan: [
    { label: "페이지", path: "/guide/plan/page" },
    { label: "컴포넌트", path: "/guide/plan/component" },
  ],

  color: [
    { label: "Color", path: "/guide/token/color" },
    { label: "Typography", path: "/guide/token/typography" },
    { label: "Spacing", path: "/guide/token/spacing" },
    { label: "Radius", path: "/guide/token/radius" },
    { label: "Shadow", path: "/guide/token/shadow" },
  ],

  component: [
    { label: "Button", path: "/guide/component/button" },
    { label: "LinkButton", path: "/guide/component/linkButton" },
    { label: "InputField", path: "/guide/component/textField" },
    { label: "Checkbox", path: "/guide/component/checkbox" },
    { label: "Radio", path: "/guide/component/radio" },
    { label: "Badge", path: "/guide/component/badge" },
    { label: "Card", path: "/guide/component/card" },
    { label: "Title", path: "/guide/component/title" },
    { label: "Toast", path: "/guide/component/toast" },
    { label: "Logo", path: "/guide/component/logo" },
    { label: "InfoList", path: "/guide/component/infoList" },
    { label: "FileUploader", path: "/guide/component/fileUploader" },
  ],
};
